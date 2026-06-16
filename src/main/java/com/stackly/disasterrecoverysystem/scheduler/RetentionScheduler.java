package com.stackly.disasterrecoverysystem.scheduler;

import com.stackly.disasterrecoverysystem.entity.BackupMetadata;
import com.stackly.disasterrecoverysystem.repository.BackupMetadataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
@RequiredArgsConstructor
public class RetentionScheduler {

    private final BackupMetadataRepository repository;

    @Scheduled(fixedRate = 300000)
    public void cleanupOldBackups() {

        List<BackupMetadata> backups = repository.findAll();

        Instant cutoff = Instant.now().minus(30, ChronoUnit.DAYS);

        for (BackupMetadata backup : backups) {

            if (backup.getCreatedAt() != null &&
                    backup.getCreatedAt().isBefore(cutoff)) {

                try {

                    Files.deleteIfExists(Path.of(backup.getStorageLocation()));
                    repository.delete(backup);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}