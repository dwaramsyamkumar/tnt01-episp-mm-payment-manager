package com.lbg.episp.payment.manager.exception;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class CircuitBreakerOpenException extends RuntimeException {
    private static final long serialVersionUID = 6187440351317310431L;

    private Error error;

    @JsonIgnore
    private HttpStatus httpStatus;

    public CircuitBreakerOpenException(Exception e) {
        super(e);
    }
    public CircuitBreakerOpenException(final String code, final String message, final HttpStatus httpStatus) {
        super();
        this.error = new Error(code, message, httpStatus.value());
        this.httpStatus = httpStatus;
    }

}