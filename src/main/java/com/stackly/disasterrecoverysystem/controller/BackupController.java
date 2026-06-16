package com.stackly.disasterrecoverysystem.controller;

import com.stackly.disasterrecoverysystem.entity.BackupMetadata;
import com.stackly.disasterrecoverysystem.repository.BackupMetadataRepository;
import com.stackly.disasterrecoverysystem.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BackupController {

    private final DatabaseBackupService backupService;
    private final BackupMetadataRepository repository;
    private final IncrementalBackupService incrementalBackupService;
    private final ParallelBackupService parallelBackupService;
    private final FileStorageBackupService fileStorageBackupService;
    private final FileRestoreService fileRestoreService;

    @GetMapping("/backup")
    public String backup() {
        return backupService.createBackup();
    }
    @GetMapping("/backups")
    public List<BackupMetadata> getAllBackups() {
        return repository.findAll();
    }
    @GetMapping("/backups/{id}")
    public BackupMetadata getBackupById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Backup not found"));
    }
    @PostMapping("/backup/incremental")
    public String createIncrementalBackup() {
        return incrementalBackupService.createIncrementalBackup();
    }

    @GetMapping("/backup/parallel")
    public String parallelBackup() throws Exception {
        parallelBackupService.runParallelBackups();
        return "Parallel Backups Completed";
    }

    @GetMapping("/backup/files")
    public String backupFiles() throws Exception {
        return fileStorageBackupService.backupFiles();
    }
    @GetMapping("/restore/files")
    public String restoreFiles() throws Exception {
        return fileRestoreService.restoreFiles();
    }
    @GetMapping("/restore/file/{fileName}")
    public String restoreSingleFile(@PathVariable String fileName) throws Exception {
        return fileRestoreService.restoreSingleFile(fileName);
    }
}