package net.skillspire.fleet.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.model.*;
import org.mockito.ArgumentCaptor;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties={"fleet.bucket=unit-test-only","fleet.baseline=false"})
@AutoConfigureMockMvc
class CloudTest {
    @Autowired MockMvc mvc;
    @MockitoBean S3Client s3;
    @Autowired com.fasterxml.jackson.databind.ObjectMapper mapper;

    @Test void writesActualSummary() throws Exception {
        mvc.perform(get("/fleet/summary")).andExpect(status().isOk())
            .andExpect(jsonPath("$.vehicleCount").value(4))
            .andExpect(jsonPath("$.totalDailyRate").value(360));
        mvc.perform(post("/fleet/export")).andExpect(status().isOk());
        var request = ArgumentCaptor.forClass(PutObjectRequest.class);
        var body = ArgumentCaptor.forClass(RequestBody.class);
        verify(s3).putObject(request.capture(), body.capture());
        assertEquals("unit-test-only",request.getValue().bucket());
        assertTrue(request.getValue().key().startsWith("reports/"));
        try (var stream = body.getValue().contentStreamProvider().newStream()) {
            assertEquals(mapper.readTree("{\"vehicleCount\":4,\"totalDailyRate\":360}"),
                         mapper.readTree(stream));
        }
    }

    @Test void handlesFailure() throws Exception {
        when(s3.putObject(any(PutObjectRequest.class),any(RequestBody.class)))
            .thenThrow(S3Exception.builder().statusCode(403).message("private detail").build());
        mvc.perform(post("/fleet/export")).andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.error").value("Export failed"))
            .andExpect(jsonPath("$.id").isNotEmpty());
    }
}
