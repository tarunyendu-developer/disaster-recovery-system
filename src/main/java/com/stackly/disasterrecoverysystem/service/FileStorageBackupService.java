package com.stackly.disasterrecoverysystem.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;

@Service
public class FileStorageBackupService {

    public String backupFiles() throws IOException {

        Path source = Paths.get("uploads");
        Path target = Paths.get("backups/files");

        Files.createDirectories(target);

        Files.walk(source)
                .filter(Files::isRegularFile)
                .forEach(file -> {
                    try {
                        Files.copy(
                                file,
                                target.resolve(file.getFileName()),
                                StandardCopyOption.REPLACE_EXISTING
                        );
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });

        return "Files backed up successfully";
    }
}