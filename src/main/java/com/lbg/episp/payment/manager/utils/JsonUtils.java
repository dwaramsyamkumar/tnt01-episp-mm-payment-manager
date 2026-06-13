package com.lbg.episp.payment.manager.utils;

import com.fasterxml.jackson.core.JsonProcessingException;

import com.fasterxml.jackson.core.type.TypeReference;

import com.fasterxml.jackson.databind.DeserializationFeature;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.lbg.episp.payment.manager.exception.InfrastructureServiceException;

import java.util.Map;

public final class JsonUtils {
    private static ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, true)
            .configure(DeserializationFeature.FAIL_ON_TRAILING_TOKENS, true)
            .configure(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY, true);

    private JsonUtils() {

    }

    /**
     * Serialize a JavaBeans object into JSON string.
     *
     * @param value JavaBeans object
     * @return JSON string
     */

    public static String serialize(final Object value) throws InfrastructureServiceException {
        try {
            return mapper.writeValueAsString(value);
        } catch (final JsonProcessingException e) {
            throw new InfrastructureServiceException(e, "Exception while processing");
        }
    }

    public static <T> Map<String, T> deserializeIntoMap(String content, TypeReference<Map<String, T>> t) throws InfrastructureServiceException {
        try {
            return mapper.readValue(content, t);
        } catch (JsonProcessingException e) {
            throw new InfrastructureServiceException(e, "Exception while deserialising");
        }
    }
}