package com.lbg.episp.payment.manager.enums;

import lombok.Getter;

@Getter
public enum AuditEvent {
    PAYMENT_INITIATION_REQUEST("PI02", "PaymentInitiationRequested", "0"),
    PAYMENT_INITIATION_SUCCESS("PI83", "PaymentInitiationSuccessful", "0"),
    PAYMENT_INITIATION_UNSUCCESS("PI04", "PaymentInitiationUnsuccessful", "0");

    private final String code;
    private final String text;
    private String returnCode;

    AuditEvent(String code, String text, String returnCode) {
        this.code = code;
        this.text = text;
        this.returnCode = returnCode;
    }

    public AuditEvent withReturnCode(String returnCode) {
        this.returnCode = returnCode;
        return this;
    }
}