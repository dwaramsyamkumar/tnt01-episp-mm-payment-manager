package com.lbg.episp.payment.manager.exception;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class InfrastructureServiceException extends RuntimeException {

    /**
     *
     */
    private static final long serialVersionUID = -2141527483412201395L;
    private final transient List<StatusCodeDetails> config = new ArrayList<>();

    public InfrastructureServiceException(String message) {
        super(message);
    }

    public InfrastructureServiceException(Exception e) {
        super(e);
    }

    public InfrastructureServiceException(Exception e, String string) {
        super(string, e);
    }

    public InfrastructureServiceException(String message, StatusCodeDetails... config) {
        super(message);
        this.config.addAll(Arrays.asList(config));
    }

    public List<StatusCodeDetails> getconfig() {
        return Collections.unmodifiableList(this.config);
    }
}
