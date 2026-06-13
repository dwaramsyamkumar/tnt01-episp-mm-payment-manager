package com.lbg.episp.payment.manager.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lbg.episp.payment.manager.exception.BadRequestException;
import com.lbg.episp.payment.manager.exception.ErrorData;
import com.lbg.episp.payment.manager.exception.NotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import io.micrometer.core.instrument.util.IOUtils;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FeignResponseErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder errorDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        ErrorData errorData = parseErrorResponse(response);
        if (errorData == null) {
            return errorDecoder.decode(methodKey, response);
        } else {
            return switch (response.status()) {
                case 400 -> new BadRequestException(
                        getErrorCode(errorData), errorData.getErrorMessage());
                case 404 -> new NotFoundException(getErrorCode(errorData), errorData.getErrorMessage());
                default -> errorDecoder.decode(methodKey, response);
            };
        }
    }

    private ErrorData parseErrorResponse(Response response) {
        ErrorData errorData = null;
        try (InputStream responseBody = response.body().asInputStream()) {
            ObjectMapper objectMapper = new ObjectMapper();
            String result = IOUtils.toString(responseBody, StandardCharsets.UTF_8);
            log.error("Raw Error Response: {}", result);
            errorData = objectMapper.readValue(result, ErrorData.class);
        } catch (IOException ex) {
            log.warn("Exception parsing error response body in Error decoder");
        }
        return errorData;
    }

    private static String getErrorCode(ErrorData errorData) {
        return errorData.getErrors().get().getCode();
    }
}