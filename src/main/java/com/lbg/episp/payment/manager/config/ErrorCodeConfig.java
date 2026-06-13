package com.lbg.episp.payment.manager.config;

import com.fasterxml.jackson.core.type.TypeReference;

import com.lbg.episp.payment.manager.utils.JsonUtils;

import com.lbg.episp.payment.manager.exception.InfrastructureServiceException;

import com.lbg.episp.payment.manager.exception.StatusCodeDetails;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import org.springframework.core.io.Resource;

import org.springframework.core.io.ResourceLoader;

import java.io.BufferedReader;

import java.io.IOException;

import java.io.InputStream;

import java.io.InputStreamReader;

import java.nio.charset.StandardCharsets;

import java.util.Map;

import java.util.stream.Collectors;

@Configuration
public class ErrorCodeConfig {

    String readErrorFilesAsString(Resource fileResource) throws IOException {

        InputStream resource = fileResource.getInputStream();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource, StandardCharsets.UTF_8))) {

            return reader.lines().collect(Collectors.joining("\n"));

        }

    }
    /**
     * Create errorCode bean reading Error
     *
     * @return
     */
    @Bean(name = "errorcodes")
    public Map<String, StatusCodeDetails> errorCodes(ResourceLoader resourceLoader) {
        Resource fileResource = resourceLoader.getResource("classpath:config/errors/ErrorCodeDesc.json");
        Map<String, StatusCodeDetails> error;

        try {
            error = JsonUtils.deserializeIntoMap(readErrorFilesAsString(fileResource), new TypeReference<Map<String, StatusCodeDetails>>() {
            });
        } catch (IOException e) {
            throw new InfrastructureServiceException(e.getMessage());
        }
        return error;
    }
}