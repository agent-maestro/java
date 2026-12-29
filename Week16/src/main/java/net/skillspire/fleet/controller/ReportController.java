package net.skillspire.fleet.controller;

import net.skillspire.fleet.service.ReportService;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import software.amazon.awssdk.services.s3.model.S3Exception;
import java.util.Map;
import java.util.UUID;

@RestController
@ConditionalOnProperty(name = "fleet.bucket")
class ReportController {
    private static final Logger log = LoggerFactory.getLogger(ReportController.class);
    private final ReportService service;
    private final ObservationRegistry registry;

    ReportController(ReportService service, ObservationRegistry registry) {
        this.service = service;
        this.registry = registry;
    }

    @PostMapping("/fleet/export")
    ResponseEntity<Map<String,String>> export() {
        String id = UUID.randomUUID().toString();
        try {
            String key = Observation.createNotStarted("fleet.export.controller", registry)
                .observe(service::export);
            log.info("export id={} result=uploaded key={}", id, key);
            return ResponseEntity.ok(Map.of("id",id,"key",key));
        } catch (RuntimeException ex) {
            if ("fleet.bucket is blank".equals(ex.getMessage())) {
                log.error("export id={} cause=InvalidConfiguration field=fleet.bucket reason=blank", id);
            } else if (ex instanceof S3Exception s) {
                log.error("export id={} operation=PutObject awsStatus={} code={} awsRequest={}",
                    id, s.statusCode(), s.awsErrorDetails() == null ? "unknown" : s.awsErrorDetails().errorCode(), s.requestId());
            } else {
                log.error("export id={} cause={}", id, ex.getClass().getSimpleName());
            }
            return ResponseEntity.internalServerError().body(Map.of("id",id,"error","Export failed"));
        }
    }
}
