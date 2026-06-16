package com.stackly.disasterrecoverysystem.service;

import com.stackly.disasterrecoverysystem.entity.BackupMetadata;
import com.stackly.disasterrecoverysystem.entity.BackupStatus;
import com.stackly.disasterrecoverysystem.entity.BackupType;
import com.stackly.disasterrecoverysystem.repository.BackupMetadataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IncrementalBackupService {

    private final BackupMetadataRepository repository;
    private final DatabaseBackupService backupService;

    public BackupMetadata getLastSuccessfulBackup() {

        return repository.findTop1ByTypeAndStatusOrderByTimestampDesc(BackupType.FULL, BackupStatus.COMPLETED)
                .stream()
                .findFirst()
                .orElse(null);
    }
    public String createIncrementalBackup() {

        BackupMetadata parentBackup =
                getLastSuccessfulBackup();

        if (parentBackup == null) {
            throw new RuntimeException(
                    "No full backup found. Create a full backup first."
            );
        }

        String backupFile =
                backupService.createBackup(
                        BackupType.INCREMENTAL
                );

        return "Incremental Backup Created : "
                + backupFile;
    }
}