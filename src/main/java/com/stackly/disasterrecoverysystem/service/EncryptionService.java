package com.stackly.disasterrecoverysystem.service;

import com.stackly.disasterrecoverysystem.config.AppConfig;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;

@Service
public class EncryptionService {

    private static final String ALGORITHM = "AES/GCM/NoPadding";
    private static final int IV_LENGTH_BYTES = 12;
    private static final int TAG_LENGTH_BITS = 128;

    private final SecretKeySpec key;

    public EncryptionService(AppConfig config) {

        byte[] keyBytes = config.getBackup().getEncryptionKey().getBytes();
        this.key = new SecretKeySpec(keyBytes, "AES");
    }

    public Path encrypt(Path input, Path output) throws Exception {

        byte[] iv = new byte[IV_LENGTH_BYTES];

        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance(ALGORITHM);

        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(TAG_LENGTH_BITS, iv));

        try (OutputStream fos = Files.newOutputStream(output)) {

            fos.write(iv);

            try (CipherOutputStream cos = new CipherOutputStream(fos, cipher);

                 InputStream fis = Files.newInputStream(input)) {

                fis.transferTo(cos);
            }
        }

        return output;
    }
    public Path decrypt(Path input,
                        Path output) throws Exception {

        try (InputStream fis = Files.newInputStream(input)) {

            byte[] iv = fis.readNBytes(12);

            Cipher cipher =
                    Cipher.getInstance("AES/GCM/NoPadding");

            cipher.init(
                    Cipher.DECRYPT_MODE,
                    key,
                    new GCMParameterSpec(128, iv)
            );

            try (CipherInputStream cis =
                         new CipherInputStream(fis, cipher);

                 OutputStream fos =
                         Files.newOutputStream(output)) {

                cis.transferTo(fos);
            }
        }

        return output;
    }

}