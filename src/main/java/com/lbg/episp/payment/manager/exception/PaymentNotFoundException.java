package com.lbg.episp.payment.manager.exception;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
public class PaymentNotFoundException extends RuntimeException {

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;

    public PaymentNotFoundException(String code, String message, HttpStatus httpStatus) {

        super(message);

        this.code = code;

        this.message = message;

        this.httpStatus = httpStatus;

    }

    public ErrorData.Error getError() {
        return new ErrorData.Error(code, message);
    }

}