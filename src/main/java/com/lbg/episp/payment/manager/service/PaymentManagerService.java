package com.lbg.episp.payment.manager.service;

import com.lbg.episp.payment.manager.model.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public interface PaymentManagerService {
    String generatePaymentRequestUrl(String authorization, String name, String name1, @NotBlank String correlationId, String lbgClientId, @Valid PaymentRequest payment) throws Exception;
/*
    PaymentResponse generateSWPaymentRequestUrl(String partyId, String lbgBrand, String LbgJourneyId, String correlationId, String lbgClientId, PaymentData payment) throws Exception;

    List<TranformedPaymentStatusResponse> paymentStatus(String authorization, String lbgBrand, String lbgJourneyId, String correlationId, String error, String errorType, String errorReason, String message, String trackingId, String paymentRequestId) throws Exception;

    TranformedPaymentDataStatusResponse paymentSWStatus(String authorization, String lbgBrand, String lbgJourneyId, String correlationId, String error, String errorType, String errorReason, String message, String trackingId, String paymentRequestId)  throws Exception;

    void updatePaymentIdStatus(String lbgJourneyId, String correlationId) throws Exception;*/
}
