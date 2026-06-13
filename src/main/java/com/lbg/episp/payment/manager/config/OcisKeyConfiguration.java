package com.lbg.episp.payment.manager.config;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
@Slf4j
public class OcisKeyConfiguration {

    @Value("${ocisConfiguration.clientId}")
    private String clientIdPath;

    @Value("${ocisConfiguration.clientSecret}")
    private String clientSecretPath;

    @Value("${ocisConfiguration.keyStore}")
    private String keyStorePath;

    @Value("${ocisConfiguration.trustStore}")
    private String trustStorePath;

    @Value("${ocisConfiguration.keyPassword}")
    private String keyPasswordPath;

    @Value("${encryption.aes.key}")
    private String aesKeyPath;

    @Getter
    private InputStream keyStore;

    @Getter
    private InputStream trustStore;

    @Getter
    private String keyPassword;

    @Getter
    private String clientId;

    @Getter
    private String clientSecret;

    @Getter
    private String aeskey;

    @PostConstruct
    public void init() {

        keyStore = getVaultSecretAsInputStream(keyStorePath);
        trustStore = getVaultSecretAsInputStream(trustStorePath);
        keyPassword = getVaultSecretAsText(keyPasswordPath);
        clientId = getVaultSecretAsText(clientIdPath);
        clientSecret = getVaultSecretAsText(clientSecretPath);
        aeskey = getVaultSecretAsText(aesKeyPath);

    }

    private String getVaultSecretAsText(String secretPath) {
        try (InputStream vaultSecretAsInputStream = getVaultSecretAsInputStream(secretPath)) {
            return new String(vaultSecretAsInputStream.readAllBytes(), StandardCharsets.UTF_8)
                    .trim();
        } catch (Exception ex) {
            log.error("Exception occurred while loading vault secret {}", secretPath, ex);
        }
        return "";
    }

    private InputStream getVaultSecretAsInputStream(String secretPath) {

        Path vaultPath = Paths.get(secretPath);
        log.info("Configured vault file path: {}", vaultPath);
        InputStream inputStream = null;
        try {
            /*
             * For BLD env key will be fetched from classpath
             * For RTL environments key will be fetched from vault
             */
            if (Files.exists(vaultPath)) {
                log.info("Fetching secrets from vault: {}", secretPath);
                inputStream = Files.newInputStream(vaultPath);
            } else {
                log.info("Fetching secrets from classpath: {}", secretPath);
                inputStream = new ClassPathResource(secretPath).getInputStream();
            }
        } catch (Exception ex) {
            log.error("Error loading vault secrets", ex);
        }
        return inputStream;
    }
}