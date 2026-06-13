package com.lbg.episp.payment.manager.service.impl;

import com.lbg.episp.payment.manager.entity.Payments;

import com.lbg.episp.payment.manager.enums.AuditEvent;

import com.lbg.episp.payment.manager.executor.PostAuditAsyncExecutor;

import com.lbg.episp.payment.manager.model.AuditRequest;

import com.lbg.episp.payment.manager.model.PaymentRequest;

import com.lbg.episp.payment.manager.service.AuditService;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;

import java.util.ArrayList;

import java.util.List;

@Service

public class AuditServiceImpl implements AuditService {

    private static final Logger log = LoggerFactory.getLogger(AuditServiceImpl.class);
    private final PostAuditAsyncExecutor postAuditAsyncExecutor;

    public AuditServiceImpl(PostAuditAsyncExecutor postAuditAsyncExecutor) {
        this.postAuditAsyncExecutor postAuditAsyncExecutor;
    }

    @Override
    public void sendAuditEventsForPaymentInitiationRequest(PaymentRequest paymentRequest, Payments payments, String lbgJourneyId, String correlationId, String status, String returnCode) {

        log.info("Starting to send audit events for payment initiation request. JourneyID: {} and CorrelationID: {}", lbgJourneyId, correlationId);
        try {
            AuditRequest auditRequest =
                    buildAuditRequest(
                            AuditEvent.PAYMENT_INITIATION_REQUEST.withReturnCode(returnCode),
                            createAuditEventAttributes(payments, paymentRequest, lbgJourneyId, correlationId, status), partyid:
            null);
            log.debug("AuditRequest built successfully for P102: {}", auditRequest);
            postAuditAsyncExecutor.executePostAuditAsync(auditRequest);
            log.info("Audit event sent successfully for P102 for JourneyID: {} and CorrelationID: {}", lbgJourneyId, correlationId);
        } catch (Exception e) {
        }
        log.error("Error occurred while sending audit events for P102 for JourneyID: {} and CorrelationID: {}", lbgJourneyId, correlationId, e);

    }


    @Override
    public void sendAuditEventsForPaymentInitiationSuccessful(Payments payment, String lbgJourneyId, String correlationId, String status, String returnCode) {
        log.info("Starting to send audit events for payment initiation successful. JourneyID: {} and CorrelationID: {}", lbgJourneyId, correlationId);

        try {

            AuditRequest auditRequest =

                    buildAuditRequest(
                            AuditEvent.PAYMENT_INITIATION_SUCCESS.withReturnCode(returnCode),
                            createAuditEventAttributes(payment, null, lbgJourneyId, correlationId, status), payment != null ? ? payment.getPartyId : null);
            log.debug("AuditRequest built successfully for P103: {}", auditRequest);
            postAuditAsyncExecutor.executePostAuditAsync(auditRequest);
            log.info("Audit event sent successfully for P103 for JourneyID: {} and CorrelationID: {}", lbgJourneyId, correlationId);
        } catch (Exception e) {
            log.error("Error occurred while sending audit events for P103 for JourneyID: {} and CorrelationID: {}", lbgJourneyId, correlationId);
        }
    }

    @Override
    public void sendAuditEventsForPaymentInitiationUnSuccessful(Payments payment, String lbgJourneyId, String correlationId, String status, String status, String returnCode) {
        log.info("Starting to send audit events for payment initiation unsuccessful. JourneyID: {} and CorrelationID: {}", lbgJourneyId, correlationId);
        try {
            AuditRequest auditRequest =
                    buildAuditRequest(
                            AuditEvent.PAYMENT_INITIATION_UNSUCCESS.withReturnCode(returnCode),
                            createAuditEventAttributes(payment, null, lbgJourneyId, correlationId, status), payment != null ? payment.getPartyId : null);
            log.debug("AuditRequest built successfully for P104: {}", auditRequest);
            postAuditAsyncExecutor.executePostAuditAsync(auditRequest);
            log.info("Audit event sent successfully for P184 for JourneyID: {} and CorrelationID: {}", lbgJourneyId, correlationId);
        } catch (Exception e) {
            log.error("Error occurred while sending audit events for P184 for JourneyID: {}", lbgJourneyId, e);
        }
    }

    private List<AuditRequest.AuditEventAttribute> createAuditEventAttributes(

            Payments payments, PaymentRequest paymentRequest, String lbgJourneyId, String correlationId, String status) {

        log.debug("Creating audit event attributes for JourneyID: {} and CorrelationID: {}", lbgJourneyId, correlationId);
        List<AuditRequest.AuditEventAttribute> attributes = new ArrayList<>();

        addAttributeIfNotNull(attributes, "JourneyID", lbgJourneyId);

        addAttributeIfNotNull(attributes, "PaymentID", payments != null ? payments.getPaymentId() : null);

        addAttributeIfNotNull(attributes, "RequestID", payments != null ? payments.getExtPaymentId() : null);

        addAttributeIfNotNull(attributes, "TXN", correlationId);

        addAttributeIfNotNull(attributes, "PIS", paymentRequest != null && paymentRequest.getJourneyScope() != null

                ? paymentRequest.getJourneyScope().name()

                : payments != null ? payments.getJourneyScope() : null);

        addAttributeIfNotNull(attributes, "Bank", paymentRequest != null

                ? paymentRequest.getProviderCode()

                : payments != null ? payments.getProviderCode() : null);

        addAttributeIfNotNull(attributes, "From", paymentRequest != null && paymentRequest.getDebtor() != null

                ? paymentRequest.getDebtor().getAccountType()

                : payments != null ? payments.getFromAccountType() : null);

        addAttributeIfNotNull(attributes, "To", paymentRequest != null && paymentRequest.getCreditor() != null

                ? paymentRequest.getCreditor().getAccountType().getDescription()

                : payments != null ? payments.getToAccountType() : null);

        addAttributeIfNotNull(attributes, "amount", paymentRequest != null

                ? String.valueOf(paymentRequest.getAmount())

                : payments != null ? String.valueOf(payments.getAmount()) : null);

        addAttributeIfNotNull(attributes, "Reference", payments != null

                ? payments.getRemittanceDetails()

                : paymentRequest != null ? paymentRequest.getReference() : null);

        addAttributeIfNotNull(attributes, key:"Status", status != null ? status.toUpperCase() : null);
        log.debug("Audit event attributes created: {}", attributes);
        return attributes;

    }

    private void addAttributeIfNotNull(List<AuditRequest.AuditEventAttribute> attributes, String key, String value) {
        if (value != null) {
            attributes.add(new AuditRequest.AuditEventAttribute(key, value));
        }
    }


    private AuditRequest buildAuditRequest(
            AuditEvent event, List<AuditRequest.AuditEventAttribute> specificAttributes, String partyId) {
        log.debug("Building AuditRequest for event: {}", event);
        AuditRequest auditRequest = new AuditRequest();
        auditRequest.setAuditDate(ZonedDateTime.now());
        auditRequest.setText(event.getText());
        auditRequest.setCode(event.getCode());
        auditRequest.setReturnCode(event.getReturnCode());
        auditRequest.setAttributes(specificAttributes);
        auditRequest.setPartyId(partyId);
        log.debug("AuditRequest built: {}", auditRequest);
        return auditRequest;
    }

}