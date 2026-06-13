package com.lbg.episp.payment.manager.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.List;

@Getter
public class PaymentsManagerException extends RuntimeException {
    private final String code;
    private final String message;
    private final HttpStatus httpStatus;

    public PaymentsManagerException(String code, String message, HttpStatus httpStatus) {
        super(message);
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public ErrorDetails getError() {
        return ErrorDetails.builder()
                .httpCode(httpStatus.value())
                .httpMessage(httpStatus.getReasonPhrase())
                .errors(List.of(new StatusCodeDetails(code, httpStatus.getReasonPhrase(), message)))
                .build();
    }
}