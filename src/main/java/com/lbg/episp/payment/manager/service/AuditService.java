package com.lbg.episp.payment.manager.service;

import com.lbg.episp.payment.manager.entity.Payments;
import com.lbg.episp.payment.manager.model.PaymentRequest;

import com.lbg.episp.payment.manager.model.PaymentStatusResponseList;
import com.lbg.episp.payment.manager.model.PaymentTSPResponse;

public interface AuditService {

    void sendAuditEventsForPaymentInitiationRequest (PaymentRequest paymentRequest, Payments payments, String lbgJourneyId, String correlationId, String status, String returnCode);

    void sendAuditEventsForPaymentInitiationSuccessful (Payments payment, String lbgJourneyId, String correlationId, String status, String returnCode);

    void sendAuditEventsForPaymentInitiationUnSuccessful (Payments payment, String lbgJourneyId, String correlationId, String status, String returnCode);

}