package com.stackly.disasterrecoverysystem.service;

import com.stackly.disasterrecoverysystem.dto.RestoreRequest;
import com.stackly.disasterrecoverysystem.entity.BackupMetadata;
import com.stackly.disasterrecoverysystem.entity.BackupStatus;
import com.stackly.disasterrecoverysystem.entity.RestoreLog;
import com.stackly.disasterrecoverysystem.repository.BackupMetadataRepository;
import com.stackly.disasterrecoverysystem.repository.RestoreLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.file.Path;

@Service
@RequiredArgsConstructor
public class RestoreService {

    private final BackupMetadataRepository backupRepository;
    private final RestoreLogRepository restoreRepository;
    private final EncryptionService encryptionService;
    private final CompressionService compressionService;

    public String restore(RestoreRequest request) {

        try {

            BackupMetadata backup = backupRepository.findById(request.getBackupId()).orElseThrow(() ->
                    new RuntimeException("Backup not found with id: " + request.getBackupId()));

            Path encryptedFile = Path.of(backup.getStorageLocation());
            Path compressedFile = Path.of(backup.getStorageLocation().replace(".enc", ""));

            encryptionService.decrypt(encryptedFile, compressedFile);

            Path sqlFile = compressionService.decompress(compressedFile);
            String restoreCommand = "mysql -u root -pROOT disaster_recovery_db < " + sqlFile;
            ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", restoreCommand);

            Process process = processBuilder.start();

            int exitCode = process.waitFor();

            if (exitCode != 0) {
                throw new RuntimeException("Database restore failed");
            }
            RestoreLog log =
                    RestoreLog.builder()
                            .backupId(backup.getId())
                            .status(BackupStatus.COMPLETED)
                            .build();

            restoreRepository.save(log);

            return "Database restored successfully";

        } catch (Exception e) {

            RestoreLog log =
                    RestoreLog.builder()
                            .backupId(request.getBackupId())
                            .status(BackupStatus.FAILED)
                            .errorMessage(e.getMessage())
                            .build();

            restoreRepository.save(log);

            throw new RuntimeException(e);
        }
    }
}