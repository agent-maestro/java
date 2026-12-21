package net.skillspire.fleet.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import java.util.UUID;

@Service
@ConditionalOnProperty(name = "fleet.bucket")
public class ReportService {
    private final VehicleService vehicles;
    private final ObjectMapper json;
    private final S3Client s3;
    private final ObservationRegistry registry;
    private final String bucket;

    ReportService(VehicleService vehicles, ObjectMapper json, S3Client s3,
                  ObservationRegistry registry, @Value("${fleet.bucket}") String bucket) {
        this.vehicles = vehicles;
        this.json = json;
        this.s3 = s3;
        this.registry = registry;
        this.bucket = bucket;
    }

    public String export() {
        return Observation.createNotStarted("fleet.report.service", registry).observe(() -> {
            byte[] body;
            try {
                body = json.writeValueAsBytes(vehicles.summary());
            } catch (com.fasterxml.jackson.core.JsonProcessingException ex) {
                throw new IllegalStateException("Report serialization failed", ex);
            }
            if (bucket.isBlank()) throw new IllegalStateException("fleet.bucket is blank");
            String key = "reports/" + UUID.randomUUID() + ".json";
            PutObjectRequest request = PutObjectRequest.builder().bucket(bucket).key(key)
                .contentType("application/json").build();
            Observation.createNotStarted("fleet.s3.put", registry).observe(() -> {
                s3.putObject(request, RequestBody.fromBytes(body));
            });
            return key;
        });
    }
}
