package com.lbg.episp.payment.manager.enums;

import lombok.Getter;

public enum ErrorStatus {

    BAD_REQUEST("EPISP_API_ERR_400_01", "Bad Request"),
    NOT_FOUND("EPISP_API_ERR_404_01", "Not Found"),
    SERVICE_UNAVAILABLE("EPISP_API_ERR_503_01", "Service Unavailable"),
    INTERNAL_SERVER_ERROR("EPISP_API_ERR_500_01", "Some error occurred while performing operation"),
    UNAUTHORIZED("EPISP_API_ERR_401_01", "Authentication is required and has failed or has not yet been provided."),
    NOT_IMPLEMENTED("EPISP_API_ERR_501_01", "The server does not support the functionality required to fulfill the request.");

    @Getter
    private final String code;

    private final String message;

    ErrorStatus(final String code, final String message) {
        this.code = code;
        this.message = message;
    }

    public String getMessage(final Object... args) {
        return String.format(message, args);
    }

}