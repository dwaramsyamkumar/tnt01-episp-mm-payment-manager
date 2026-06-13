package com.lbg.episp.payment.manager.exception;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PaymentManagerServiceSecurityException extends RuntimeException {

    /**
     * serialVersionUID
     */

    private static final long serialVersionUID = -4410970481525563553L;

    private final transient List<StatusCodeDetails> config = new ArrayList<>();

    public PaymentManagerServiceSecurityException(String message, StatusCodeDetails... config) {

        super(message);

        this.config.addAll(Arrays.asList(config));

    }
}