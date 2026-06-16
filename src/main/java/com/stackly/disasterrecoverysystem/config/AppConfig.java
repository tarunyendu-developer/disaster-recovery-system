package com.stackly.disasterrecoverysystem.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "dr")
@Data
public class AppConfig {

    private Backup backup = new Backup();

    @Data
    public static class Backup {

        private String localPath;
        private String encryptionKey;
        private int retentionDays;
        private int maxParallelJobs;
    }
}