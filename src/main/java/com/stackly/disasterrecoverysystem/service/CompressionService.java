package com.stackly.disasterrecoverysystem.service;

import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

@Service
public class CompressionService {

    public Path compress(Path inputFile) throws IOException {

        Path compressedFile = Path.of(inputFile.toString() + ".gz");

        try (
                FileInputStream fis = new FileInputStream(inputFile.toFile());
                FileOutputStream fos = new FileOutputStream(compressedFile.toFile());
                GZIPOutputStream gzipOut = new GZIPOutputStream(fos)
        ) {

            byte[] buffer = new byte[8192];
            int len;

            while ((len = fis.read(buffer)) > 0) {
                gzipOut.write(buffer, 0, len);
            }
        }

        return compressedFile;
    }

    public Path decompress(Path compressedFile) throws IOException {

        String originalName = compressedFile.toString().replace(".gz", "");

        Path outputFile = Path.of(originalName);

        try (
                GZIPInputStream gzipIn = new GZIPInputStream(new FileInputStream(compressedFile.toFile()));
                FileOutputStream fos = new FileOutputStream(outputFile.toFile())
        ) {

            byte[] buffer = new byte[8192];
            int len;

            while ((len = gzipIn.read(buffer)) > 0) {
                fos.write(buffer, 0, len);
            }
        }

        return outputFile;
    }
}