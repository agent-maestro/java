package net.skillspire.fleet;

import com.fasterxml.jackson.databind.JsonNode;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;
import software.amazon.awssdk.auth.credentials.*;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("integration")
class FleetHttpTest {
    @Autowired TestRestTemplate http;
    @Autowired StorageStub storage;

    // A real SDK client sends PUT requests only to the loopback listener.
    @TestConfiguration
    static class LocalStorage {
        @Bean(destroyMethod = "close")
        StorageStub storage() throws IOException {
            return new StorageStub();
        }

        @Bean
        @Primary
        S3Client localClient(StorageStub storage) {
            return S3Client.builder().region(Region.US_EAST_2)
                .endpointOverride(URI.create("http://127.0.0.1:" + storage.server.getAddress().getPort()))
                .forcePathStyle(true)
                .credentialsProvider(StaticCredentialsProvider.create(AwsBasicCredentials.create("test", "dummy")))
                .overrideConfiguration(c -> c.retryStrategy(r -> r.maxAttempts(1)))
                .build();
        }
    }

    static class StorageStub implements AutoCloseable {
        final HttpServer server;
        volatile int status;
        volatile String request;

        StorageStub() throws IOException {
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            server.createContext("/", exchange -> {
                try (exchange) {
                    exchange.getRequestBody().readAllBytes();
                    request = exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath();
                    if (status == 200) {
                        exchange.sendResponseHeaders(200, -1);
                    } else {
                        byte[] error = "<Error><Code>InternalError</Code><Message>private detail</Message></Error>"
                            .getBytes(StandardCharsets.UTF_8);
                        exchange.getResponseHeaders().set("Content-Type", "application/xml");
                        exchange.sendResponseHeaders(500, error.length);
                        exchange.getResponseBody().write(error);
                    }
                }
            });
            server.start();
        }

        public void close() { server.stop(0); }
    }

    @BeforeEach void reset() {
        storage.status = 200;
        storage.request = null;
    }

    @Test void truckLookup() {
        var response = http.getForEntity("/vehicles/T-301", JsonNode.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        var truck = response.getBody();
        assertEquals("T-301", truck.required("id").textValue());
        assertEquals("WrongBrand", truck.required("brand").textValue());
        assertEquals(2020, truck.required("year").intValue());
        assertEquals(200, truck.required("dailyRate").intValue());
    }

    @Test void fleetTotals() {
        var response = http.getForEntity("/fleet/summary", JsonNode.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(4, response.getBody().required("vehicleCount").intValue());
        assertEquals(360, response.getBody().required("totalDailyRate").intValue());
    }

    @Test void missingVehicle() {
        var response = http.getForEntity("/vehicles/X-999", String.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertFalse(response.hasBody());
    }

    @Test void malformedJson() {
        var headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        var response = http.postForEntity("/vehicles", new HttpEntity<>("{", headers), JsonNode.class);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().required("status").intValue());
        assertEquals("/vehicles", response.getBody().required("path").textValue());
    }

    @Test void exportSucceeds() {
        var response = http.postForEntity("/fleet/export", null, JsonNode.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        var body = response.getBody();
        UUID.fromString(body.required("id").textValue());
        String key = body.required("key").textValue();
        assertTrue(key.matches("reports/[a-f0-9-]{36}\\.json"));
        assertEquals("PUT /fleet-test/" + key, storage.request);
    }

    @Test void storageFailureReturnsSafeError() {
        storage.status = 500;
        var response = http.postForEntity("/fleet/export", null, JsonNode.class);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(storage.request);
        assertTrue(storage.request.startsWith("PUT /fleet-test/reports/"));
        var body = response.getBody();
        assertEquals("Export failed", body.required("error").textValue());
        UUID.fromString(body.required("id").textValue());
        assertEquals(2, body.size());
        assertEquals(HttpStatus.OK, http.getForEntity("/fleet/summary", String.class).getStatusCode());
    }
}
