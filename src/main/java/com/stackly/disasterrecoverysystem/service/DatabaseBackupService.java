package com.stackly.disasterrecoverysystem.service;

import com.stackly.disasterrecoverysystem.entity.*;
import com.stackly.disasterrecoverysystem.repository.BackupMetadataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class DatabaseBackupService {

    private final ChecksumService checksumService;
    private final EncryptionService encryptionService;
    private final BackupMetadataRepository repository;
    private final CompressionService compressionService;

    public String createBackup() {
        return createBackup(BackupType.FULL);
    }

    public String createBackup(BackupType backupType) {

        try {

            String timestamp =
                    LocalDateTime.now()
                            .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String backupFile =
                    "backups/db_backup_" + timestamp + ".sql";

            String command =
                    "mysqldump -u root -pROOT disaster_recovery_db > "
                            + backupFile;

            ProcessBuilder processBuilder =
                    new ProcessBuilder("cmd.exe", "/c", command);

            Process process = processBuilder.start();

            int exitCode = process.waitFor();

            if (exitCode != 0) {
                throw new RuntimeException("Backup failed");
            }

            Path sqlFile = Path.of(backupFile);

            Path compressedFile =
                    compressionService.compress(sqlFile);

            Path encryptedFile =
                    Path.of(compressedFile.toString() + ".enc");

            encryptionService.encrypt(
                    compressedFile,
                    encryptedFile
            );

            String checksum =
                    checksumService.computeChecksum(
                            encryptedFile
                    );

            BackupMetadata metadata =
                    BackupMetadata.builder()
                            .type(backupType)
                            .target(BackupTarget.DATABASE)
                            .storageLocation(
                                    encryptedFile.toString()
                            )
                            .status(BackupStatus.COMPLETED)
                            .checksum(checksum)
                            .sizeBytes(
                                    Files.size(encryptedFile)
                            )
                            .timestamp(Instant.now())
                            .createdAt(Instant.now())
                            .build();

            repository.save(metadata);

            return encryptedFile.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}