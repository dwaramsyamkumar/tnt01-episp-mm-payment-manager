package com.lbg.episp.payment.manager.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

/**
 * @author 8103013
 */

@Getter
@Builder
@Schema(description = "Details about the error response", requiredProperties = {"httpCode", "httpMessage", "errors"})

public class ErrorDetails {
    @Schema(description = "HTTP status code", example = "404")
    private int httpCode;

    @Schema(description = "HTTP status message")
    private String httpMessage;

    @Schema(description = "List of status code details")
    private List<StatusCodeDetails> errors;

}