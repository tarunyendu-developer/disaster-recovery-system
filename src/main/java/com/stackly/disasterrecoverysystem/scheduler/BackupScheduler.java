package com.stackly.disasterrecoverysystem.scheduler;

import com.stackly.disasterrecoverysystem.service.DatabaseBackupService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BackupScheduler {

    private final DatabaseBackupService backupService;

    @Scheduled(fixedRate = 60000)
    public void scheduleBackup() {

        System.out.println("Starting Scheduled Backup...");

        backupService.createBackup();

        System.out.println("Scheduled Backup Completed");
    }
}