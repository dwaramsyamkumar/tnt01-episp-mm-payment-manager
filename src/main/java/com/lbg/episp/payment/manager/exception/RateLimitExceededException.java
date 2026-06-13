package com.lbg.episp.payment.manager.exception;

public class RateLimitExceededException extends RuntimeException {
    RateLimitExceededException(String message) {
        super(message);
    }
}