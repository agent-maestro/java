package net.skillspire.fleet.util;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import java.time.Duration;

@Configuration
@ConditionalOnProperty(name = "fleet.bucket")
class ReportConfig {
    @Bean
    S3Client reportClient() {
        return S3Client.builder().region(Region.US_EAST_2)
            .overrideConfiguration(c -> c.apiCallTimeout(Duration.ofSeconds(15)))
            .build();
    }
}
