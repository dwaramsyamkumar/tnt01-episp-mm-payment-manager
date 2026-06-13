package com.lbg.episp.payment.manager.utils;

import com.lbg.episp.payment.manager.config.OcisKeyConfiguration;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Configuration
public class AESGCMUtil {

    private final OcisKeyConfiguration ocisKeyConfiguration;

    private final String aesGcmKey;

    private static final String AES = "AES";

    private static final String AES_GCM_NO_PADDING = "AES/GCM/NoPadding";

    private static final int GCM_TAG_LENGTH = 16; // 128 bits

    private static final int IV_LENGTH = 12; // 96 bits

    private static final int KEY_SIZE = 256; // 256 bits

    private SecretKey aesGcmSecretKey;

    public AESGCMUtil(OcisKeyConfiguration ocisKeyConfiguration) {
        this.ocisKeyConfiguration = ocisKeyConfiguration;
        this.aesGcmKey = ocisKeyConfiguration.getAeskey();
    }

    @PostConstruct
    public void init() {
        aesGcmSecretKey = new SecretKeySpec(aesGcmKey.getBytes(), AES);
    }

// Encrypt a plaintext string and prepend IV to the ciphertext

    public String encrypt(String plaintext) throws Exception {

        byte[] iv = new byte[IV_LENGTH];

        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance(AES_GCM_NO_PADDING);

        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH * 8, iv);

        cipher.init(Cipher.ENCRYPT_MODE, aesGcmSecretKey, gcmParameterSpec);

        byte[] ciphertext = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));

        byte[] combined = new byte[iv.length + ciphertext.length];

        System.arraycopy(iv, 0, combined, 0, iv.length);

        System.arraycopy(ciphertext, 0, combined, iv.length, ciphertext.length);

        return Base64.getEncoder().encodeToString(combined);

    }

// Decrypt a ciphertext string with IV prepended

    public String decrypt(String ciphertext) throws Exception {

        byte[] decoded = Base64.getDecoder().decode(ciphertext);

        byte[] iv = new byte[IV_LENGTH];

        System.arraycopy(decoded, 0, iv, 0, IV_LENGTH);

        byte[] actualCiphertext = new byte[decoded.length - IV_LENGTH];

        System.arraycopy(decoded, IV_LENGTH, actualCiphertext, 0, actualCiphertext.length);

        Cipher cipher = Cipher.getInstance(AES_GCM_NO_PADDING);

        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH * 8, iv);

        cipher.init(Cipher.DECRYPT_MODE, aesGcmSecretKey, gcmParameterSpec);

        byte[] plaintext = cipher.doFinal(actualCiphertext);

        return new String(plaintext, StandardCharsets.UTF_8);
    }
}