package com.stackly.disasterrecoverysystem.service;

import com.stackly.disasterrecoverysystem.entity.BackupType;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class ParallelBackupService {

    private final DatabaseBackupService databaseBackupService;

    @Async
    public CompletableFuture<String> runFullBackup() {

        String result = databaseBackupService.createBackup();

        return CompletableFuture.completedFuture(result);
    }
    @Async
    public CompletableFuture<String> runIncrementalBackup() {

        String result =
                databaseBackupService.createBackup(
                        BackupType.INCREMENTAL
                );

        return CompletableFuture.completedFuture(result);
    }

    public void runParallelBackups() throws Exception {

        CompletableFuture<String> fullBackup =
                runFullBackup();

        CompletableFuture<String> incrementalBackup =
                runIncrementalBackup();

        CompletableFuture.allOf(
                fullBackup,
                incrementalBackup
        ).join();

        System.out.println(
                "Parallel Backups Completed"
        );
    }
}