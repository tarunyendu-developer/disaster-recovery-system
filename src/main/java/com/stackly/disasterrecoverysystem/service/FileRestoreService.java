package com.stackly.disasterrecoverysystem.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;

@Service
public class FileRestoreService {

    public String restoreFiles() throws IOException {

        Path source =
                Paths.get("backups/files");

        Path target =
                Paths.get("uploads");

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

        return "Files restored successfully";
    }

    public String restoreSingleFile(
            String fileName)
            throws IOException {

        Path source =
                Paths.get(
                        "backups/files/" + fileName
                );

        Path target =
                Paths.get(
                        "uploads/" + fileName
                );

        Files.copy(
                source,
                target,
                StandardCopyOption.REPLACE_EXISTING
        );

        return fileName + " restored successfully";
    }
}