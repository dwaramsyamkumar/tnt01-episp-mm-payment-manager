package com.lbg.episp.payment.manager.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lbg.episp.payment.manager.client.EntitlementClient;
import com.lbg.episp.payment.manager.client.TspAdopterClient;
import com.lbg.episp.payment.manager.config.EntitlementKeyConfiguration;
import com.lbg.episp.payment.manager.config.HoAccountsConfig;
import com.lbg.episp.payment.manager.constants.HeaderConstants;
import com.lbg.episp.payment.manager.entity.PaymentDetails;
import com.lbg.episp.payment.manager.entity.PaymentHistory;
import com.lbg.episp.payment.manager.entity.Payments;
import com.lbg.episp.payment.manager.enums.*;
import com.lbg.episp.payment.manager.exception.CircuitBreakerOpenException;
import com.lbg.episp.payment.manager.exception.PaymentNotFoundException;
import com.lbg.episp.payment.manager.exception.PaymentsManagerException;
import com.lbg.episp.payment.manager.model.*;
import com.lbg.episp.payment.manager.repository.PaymentDetailsRepo;
import com.lbg.episp.payment.manager.repository.PaymentHistoryRepo;
import com.lbg.episp.payment.manager.repository.PaymentsRepo;
import com.lbg.episp.payment.manager.service.AuditService;
import com.lbg.episp.payment.manager.service.OCISService;
import com.lbg.episp.payment.manager.service.PaymentManagerService;
import com.lbg.episp.payment.manager.utils.AESGCMUtil;
import com.lbg.episp.payment.manager.utils.CreditCardBrandUtil;
import com.lbg.episp.payment.manager.utils.TokenUtil;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Supplier;

import static com.lbg.episp.payment.manager.constants.HeaderConstants.SW;
import static com.lbg.episp.payment.manager.constants.HeaderConstants.USER_TYPE_CUS;
import static com.lbg.episp.payment.manager.constants.PaymentManagerServiceApiConstants.*;
import static com.lbg.episp.payment.manager.enums.BankingChannel.getChannelNameFromBrand;


@Slf4j
@Service
public class PaymentManagerServiceImpl implements PaymentManagerService {

    private final TspAdopterClient tspAdopterClient;
    private final PaymentHistoryRepo paymentHistoryRepo;
    private final PaymentsRepo paymentsRepo;
    private final PaymentDetailsRepo paymentDetailsRepo;
    private final AuditService auditService;
    private final AESGCMUtil aesGcmUtil;
    private final OCISService ocisService;
    private final HoAccountsConfig hoAccountsConfig;
    private final EntitlementClient entitlementClient;
    private final EntitlementKeyConfiguration entitlementKeyConfiguration;
    private final ObjectMapper objectMapper;
    private final ObjectMapper lenientObjectMapper;

    public PaymentManagerServiceImpl(TspAdopterClient tspAdopterClient,
                                     PaymentHistoryRepo paymentHistoryRepo,
                                     PaymentsRepo paymentsRepo,
                                     PaymentDetailsRepo paymentDetailsRepo,
                                     AuditService auditService,
                                     AESGCMUtil aesGcmUtil,
                                     OCISService ocisService,
                                     HoAccountsConfig hoAccountsConfig,
                                     EntitlementClient entitlementClient,
                                     EntitlementKeyConfiguration entitlementKeyConfiguration,
                                     @Qualifier("strictObjectMapper") ObjectMapper objectMapper,
                                     @Qualifier("lenientObjectMapper") ObjectMapper lenientObjectMapper) {
        this.tspAdopterClient = tspAdopterClient;
        this.paymentHistoryRepo = paymentHistoryRepo;
        this.paymentsRepo = paymentsRepo;
        this.paymentDetailsRepo = paymentDetailsRepo;
        this.auditService = auditService;
        this.aesGcmUtil = aesGcmUtil;
        this.ocisService = ocisService;
        this.hoAccountsConfig = hoAccountsConfig;
        this.entitlementClient = entitlementClient;
        this.entitlementKeyConfiguration = entitlementKeyConfiguration;
        this.objectMapper = objectMapper;
        this.lenientObjectMapper = lenientObjectMapper;
    }

    @CircuitBreaker(name = "service", fallbackMethod = "generatePaymentRequestUrlFallBack")
    @Override
    public String generatePaymentRequestUrl(String authorization, String lbgBrand, String lbgJourneyId, String correlationId, String lbgClientId, PaymentRequest payments) throws Exception {
        log.info("Generating payment request URL for journeyId: {}", lbgJourneyId);

        String paymentId = UUID.randomUUID().toString();
        String consentId = UUID.randomUUID().toString();

        log.info("Generated paymentId: {}, consentId: {}", paymentId, consentId);
        boolean isCreditCard = CREDIT_CARD.equalsIgnoreCase(payments.getCreditor().getAccountType().getDescription());
        boolean isSW = false; //generatePaymentRequestUrl this method is being called by Non-SW brands so its always set false, for SW brand
        validateJourneyAndAccountType(lbgJourneyId, isCreditCard, payments, correlationId, isSW);
        List<ProductHeldInfo> productHeldInfos = new ArrayList<>();
        boolean skipEntitlementValidation = JourneyId.getFlagByJourneyId(lbgJourneyId);
        if (!skipEntitlementValidation) {
            productHeldInfos = getProductHeldInfos(authorization, lbgBrand, lbgJourneyId, correlationId, payments, isCreditCard);
        }
        String toAccountNumber = isCreditCard ? payments.getCreditor().getAccountNumber().trim() : payments.getCreditor().getSortCode().replace("-", "").trim() + payments.getCreditor().getAccountNumber().trim();
        Optional<ProductHeldInfo> matchedProductHeldInfo = Optional.empty();
        if (!skipEntitlementValidation) {
            matchedProductHeldInfo = productHeldInfos.stream()
                    .filter(info -> info.externalId().equals(toAccountNumber))
                    .findFirst();
        }
        if (matchedProductHeldInfo.isEmpty() && !skipEntitlementValidation) {
            log.error("Account number does not match any product held external IDs for journeyId: {}", lbgJourneyId);
            auditService.sendAuditEventsForPaymentInitiationRequest(payments, null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
            throw new PaymentsManagerException(ErrorStatus.BAD_REQUEST.getCode(), "Account number does not match any product held external IDs", HttpStatus.BAD_REQUEST);
        }
        String reference = setReferenceAndRecipient(payments, isCreditCard, matchedProductHeldInfo.orElse(null), authorization, lbgJourneyId, correlationId, lbgBrand);
        log.info("Formatted reference & recipient name for journeyId: {}", lbgJourneyId);
        Payments paymentsEntity = createPaymentsEntity(paymentId, consentId, lbgJourneyId, lbgBrand, TokenUtil.getPartyId(authorization), payments, reference, toAccountNumber);
        saveEntity(() -> paymentsRepo.save(paymentsEntity),
                "Payments", paymentId, payments, paymentsEntity, lbgJourneyId, correlationId);
        savePaymentDetails(paymentId, payments, lbgJourneyId, correlationId, paymentsEntity);
        payments.setMetadata(MetaData.builder()
                .paymentId(paymentId)
                .build());
        if (isCreditCard) {
            setHOAccountDetails(lbgBrand, payments, lbgJourneyId, correlationId, paymentsEntity);
        }
        PaymentTSPResponse paymentTSPResponse = createPaymentWithTSP(payments, lbgJourneyId, correlationId, paymentsEntity);
        updatePaymentWithExternalId(paymentId, Objects.requireNonNull(paymentTSPResponse), lbgJourneyId, correlationId, payments, paymentsEntity);
        savePaymentHistory(paymentId, payments, lbgJourneyId, correlationId, paymentsEntity);
        auditService.sendAuditEventsForPaymentInitiationRequest(payments, paymentsEntity, lbgJourneyId, correlationId,
                "CREATED", RETURN_CODE_SUCCESS);
        log.info("Payment request URL generated successfully for journeyId: {}", lbgJourneyId);
        return paymentTSPResponse.getRedirectUrl();
    }

    private String setReferenceAndRecipient(PaymentRequest payments, boolean isCreditCard, ProductHeldInfo matchedProductHeldInfo, String authorization, String lbgJourneyId, String correlationId, String lbgBrand) {
        String reference;
        if (isCreditCard) {
            String primaryAccountNumber = payments.getCreditor().getAccountNumber();
            payments.setReference(primaryAccountNumber);
            reference = "************" + primaryAccountNumber.substring(primaryAccountNumber.length() - 4);
            String recipientName = CreditCardBrandUtil.getRecipientNameForSellerLegalEntityCode(
                    Optional.ofNullable(matchedProductHeldInfo)
                            .map(ProductHeldInfo::sellerLegalEntityCode)
                            .orElse("")
            );
            payments.setRecipientName(recipientName);
        } else if (lbgBrand.equals(SW)) {
            String primaryAccountNumber = payments.getReference();
            payments.setReference(primaryAccountNumber);
            int length = primaryAccountNumber.length();
            int maskFrom = Math.max(0, length - 4);
            reference = "*".repeat(maskFrom) + primaryAccountNumber.substring(maskFrom);
            // No recipient name required for SW.
        } else {
            OCISResponse ocisResponse = fetchOCISResponse(authorization, lbgJourneyId, correlationId, payments, lbgBrand);
            String initials = Optional.ofNullable(ocisResponse.getParty().getInitials())
                    .map(list -> String.join("", list))
                    .orElse("");
            String lastName = Optional.ofNullable(ocisResponse.getParty().getLastName()).orElse("");
            reference = Optional.ofNullable(payments.getReference())
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .orElse("No reference");
            payments.setReference(reference);
            String recipientName = formatRecipientName(initials, lastName, payments);
            recipientName = StringUtils.hasText(recipientName) && recipientName.length() > 30
                    ? recipientName.substring(0, 30)
                    : recipientName;
            payments.setRecipientName(recipientName);
        }
        return reference;
    }

    private void validateJourneyAndAccountType(String lbgJourneyId, boolean isCreditCard, PaymentRequest payments, String correlationId, boolean isSW) {
        if (payments.getJourneyScope() == JourneyScope.VRP) {
            log.error("Journey validation failed: VRP feature is not yet implemented for journeyId '{}'.", lbgJourneyId);
            throw new PaymentsManagerException(ErrorStatus.NOT_IMPLEMENTED.getCode(), "VRP feature is not yet implemented for this journey.", HttpStatus.NOT_IMPLEMENTED);
        }
        if (!isSW && payments.getCreditor().getAccountType() == AccountType.VIRTUAL_CLIENT_MONEY) {
            log.error("Virtual - Client Money account type is only allowed for SW brand for journeyId: {}", lbgJourneyId);
            auditService.sendAuditEventsForPaymentInitiationRequest(payments, null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
            throw new PaymentsManagerException(ErrorStatus.BAD_REQUEST.getCode(), "Virtual Client Money account type is only allowed for SW brand", HttpStatus.BAD_REQUEST);
        }
        switch (lbgJourneyId) {
            case JOB_MANAGER_JOURNEY_ID -> {
                log.error("No payments are allowed for this journeyId: {}", lbgJourneyId);
                auditService.sendAuditEventsForPaymentInitiationRequest(payments, null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
                throw new PaymentsManagerException(ErrorStatus.BAD_REQUEST.getCode(), "No payments are allowed for this journeyId", HttpStatus.BAD_REQUEST);
            }
            case PAYCC_JOURNEY_ID -> {
                if (!isCreditCard) {
                    log.error("Only credit card payments are allowed for this journeyId: {}", lbgJourneyId);
                    auditService.sendAuditEventsForPaymentInitiationRequest(payments,
                            null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
                    throw new PaymentsManagerException(ErrorStatus.BAD_REQUEST.getCode(), "Only credit card payments are allowed for this journeyId", HttpStatus.BAD_REQUEST);
                }
            }
           /* case PAYCC_JOURNEY_ID -> {
                if (!isCreditCard) {
                    log.error("Only credit card payments are allowed for this journeyId: {}", lbgJourneyId);
                    auditService.sendAuditEventsForPaymentInitiationRequest(payments,null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
                    throw new PaymentsManagerException(ErrorStatus.BAD_REQUEST.getCode(), "Only credit card payments are allowed for this", HttpStatus.BAD_REQUEST);
                }
            }*/
            case SW_JOURNEY_ID -> {
                if (!isSW) {
                    log.error("Only SW payments are allowed for this journeyId: {}", lbgJourneyId);
                    auditService.sendAuditEventsForPaymentInitiationRequest(payments, null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
                    throw new PaymentsManagerException(ErrorStatus.BAD_REQUEST.getCode(), "Only SW payments are allowed for this journey ", HttpStatus.BAD_REQUEST);
                }
            }
            default -> {
                if (isCreditCard) {
                    log.error("Credit card payments are not allowed for this journeyId: {}", lbgJourneyId);
                    auditService.sendAuditEventsForPaymentInitiationRequest(payments, null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
                    throw new PaymentsManagerException(ErrorStatus.BAD_REQUEST.getCode(), "Credit card payments are not allowed for this ", HttpStatus.BAD_REQUEST);
                }
            }
        }
    }

    private List<ProductHeldInfo> getProductHeldInfos(String authorization, String lbgBrand, String lbgJourneyId, String correlationId, PaymentRequest payments, boolean isCreditCard) {
        EntitlementResponse entitlementResponse = null;
        try {
            String partyId = TokenUtil.getPartyId(authorization);
            log.info("Fetching entitlement accounts for partyId: {}, correlationId: {}", partyId, correlationId);
            entitlementResponse = entitlementClient.getInternalAccounts(getEntitlementRequestHeaders(partyId, correlationId), getQueryParams(isCreditCard, lbgBrand));
            log.info("Entitlement accounts fetched successfully.");
        } catch (Exception e) {
            log.error("Error while fetching entitlement accounts for partyId: {}, correlationId: {}", TokenUtil.getPartyId(authorization), correlationId, e);
            auditService.sendAuditEventsForPaymentInitiationRequest(payments, null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200004);
            throw new PaymentsManagerException(ErrorStatus.INTERNAL_SERVER_ERROR.getCode(), "Error while fetching entitlement accounts", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return
                Optional.ofNullable(entitlementResponse)
                        .map(EntitlementResponse::getEntitlements)
                        .orElse(Collections.emptyList()).stream()
                        .flatMap(entitlement -> Optional.ofNullable(entitlement.getProductHoldings())
                                .orElse(Collections.emptyList())
                                .stream()
                                .filter(product -> isCreditCard || (
                                        product.getAccountType() != null &&
                                                !BANK_CODE_OFFSHORE.equals(product.getAccountType().substring(4, 6)))
                                )
                                .map(product -> new ProductHeldInfo(
                                        isCreditCard ? product.getProductHeldExternalId() : product.getProductHeldExternalId().substring(0, Math.min(14, product.getProductHeldExternalId().length())),
                                        product.getSellerLegalEntityCode()
                                ))
                        ).toList();
    }

    private Map<String, String> getQueryParams(boolean isCreditCard, String lbgBrand) {
        Map<String, String> queryParams = new HashMap<>();
        if (isCreditCard) {
            queryParams.put(HeaderConstants.PRODUCT_HELD_EXTERNAL_SYSTEM_ID, HeaderConstants.THIRTEEN);
            queryParams.put(HeaderConstants.MASK_EXTERNAL_ID, HeaderConstants.MASK_EXTERNAL_VALUE);
        } else {
            queryParams.put(HeaderConstants.PRODUCT_HELD_EXTERNAL_SYSTEM_ID, HeaderConstants.FOUR);
        }
        queryParams.put(HeaderConstants.AMENDMENT_STATUS_CODE, AMENDMENT_STATUS_A);
        queryParams.put(HeaderConstants.DELIVERY_CHANNEL_TYPE_CODE, getChannelNameFromBrand(lbgBrand));
        queryParams.put(HeaderConstants.DELIVERY_CHANNEL_USER_ROLE_CODE, USER_TYPE_CUS);
        queryParams.put(HeaderConstants.PRODUCT_HELD_ROLE_CODE, ROLE_CODE_010);
        queryParams.put(HeaderConstants.PRODUCT_HELD_STATUS_CODE, STATUS_CODE_001);
        return queryParams;
    }

    private OCISResponse fetchOCISResponse(String authorization, String lbgJourneyId, String correlationId, PaymentRequest payments, String lbgBrand) {
        try {
            OCISResponse ocisResponse = getOcisResponse(authorization, lbgBrand); //Extracted the method to handle the call to OCIS for testability
            if (ocisResponse == null || ocisResponse.getParty() == null ||
                    ocisResponse.getParty().getInitials() == null || ocisResponse.getParty().getLastName() == null) {
                log.error("OCIS response, party details, initials, or last name are null for lbgJourneyId: {}, correlationId: {}", lbgJourneyId, correlationId);
                auditService.sendAuditEventsForPaymentInitiationRequest(payments, null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200004);
                throw new PaymentsManagerException(ErrorStatus.INTERNAL_SERVER_ERROR.getCode(),
                        "OCIS response, party details, initials, or last name are null", HttpStatus.INTERNAL_SERVER_ERROR);
            }
            log.info("Fetched OCIS response.");
            return ocisResponse;
        } catch (Exception e) {
            if (!(e instanceof PaymentsManagerException)) {
                log.error("Failed to fetch OCIS response for lbgJourneyId: {}, correlationId: {}", lbgJourneyId, correlationId, e);
                auditService.sendAuditEventsForPaymentInitiationRequest(payments, null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200004);
                throw new PaymentsManagerException(ErrorStatus.INTERNAL_SERVER_ERROR.getCode(),
                        "Failed to fetch OCIS response", HttpStatus.INTERNAL_SERVER_ERROR);
            }
            throw e;
        }
    }

    private OCISResponse getOcisResponse(String authorization, String lbgBrand) {
        return ocisService.fetchOCISResponse(SW.equalsIgnoreCase(lbgBrand) ? authorization : TokenUtil.getOcisPartyId(authorization), TokenUtil.getOcisPartyId(authorization), null);
    }

    private PaymentTSPResponse createPaymentWithTSP(PaymentRequest payments, String lbgJourneyId, String correlationId, Payments paymentsEntity) {
        try {
            PaymentTSPResponse paymentTSPResponse = tspAdopterClient.createPayment(payments);
            if (paymentTSPResponse == null || !StringUtils.hasText(paymentTSPResponse.getId()) || !StringUtils.hasText(paymentTSPResponse.getId())) {
                log.error("Invalid response from TSP Adopter Client for lbgJourneyId: {}, correlationId: {}", lbgJourneyId, correlationId);
                auditService.sendAuditEventsForPaymentInitiationRequest(payments, paymentsEntity, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200004);
                throw new PaymentsManagerException(ErrorStatus.INTERNAL_SERVER_ERROR.getCode(),
                        "Invalid response from TSP Adopter Client", HttpStatus.INTERNAL_SERVER_ERROR);
            }
            return paymentTSPResponse;
        } catch (Exception e) {
            if (!(e instanceof PaymentsManagerException)) {
                log.error("Failed to create payment via TSP Adopter Client for lbgJourneyId: {}, correlationId: {}", lbgJourneyId, correlationId);
                auditService.sendAuditEventsForPaymentInitiationRequest(payments, paymentsEntity, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200004);
                throw new PaymentsManagerException(ErrorStatus.INTERNAL_SERVER_ERROR.getCode(),
                        "Failed to create payment via TSP Adopter Client", HttpStatus.INTERNAL_SERVER_ERROR);
            }
            throw e;
        }
    }

    private void updatePaymentWithExternalId(String paymentId, PaymentTSPResponse paymentTSPResponse, String lbgJourneyId, String correlationId, PaymentRequest payments, Payments paymentsEntity) {
        Payments payment = paymentsRepo.findById(paymentId).orElseThrow(() -> {
            log.error("Payment not found for paymentId: {}", paymentId);
            auditService.sendAuditEventsForPaymentInitiationRequest(payments, paymentsEntity, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
            return new PaymentNotFoundException(ErrorStatus.NOT_FOUND.getCode(), "Payment not found in DB", HttpStatus.NOT_FOUND);
        });
        payment.setExtPaymentId(paymentTSPResponse.getId());
        payment.setUpdatedAt(LocalDateTime.now());
        saveEntity(() -> paymentsRepo.save(payment), "Payments", paymentId, payments, payment, lbgJourneyId, correlationId);
    }

    private String formatRecipientName(String initials, String lastName, PaymentRequest payments) {
        if (payments.getDebtor().getAccountNumber() != null && payments.getDebtor().getSortCode() != null) {
            payments.getDebtor().setLastName(lastName);
            payments.getDebtor().setFirstName(initials);
        }
        return (initials.trim() + " " + lastName.trim()).trim();
    }

    private Payments createPaymentsEntity(String paymentId, String consentId, String lbgJourneyId, String lbgBrand, String partyId, PaymentRequest payments, String reference, String toAccountNumber) throws Exception {
        return Payments.builder()
                .paymentId(paymentId)
                .consentId(consentId)
                .journeyId(lbgJourneyId)
                .journeyScope(payments.getJourneyScope().name())
                .toAccountType(payments.getCreditor().getAccountType().getDescription())
                .fromAccountType(payments.getDebtor().getAccountType())
                .brandCode(lbgBrand)
                .partyId(partyId) // For other MM journeys we are passing authorization token and for SW journey its partyId
                .providerCode(payments.getProviderCode())
                .remittanceDetails(reference)
                .status(PENDING_STATUS)
                .statusMessage(PENDING_STATUS)
                .amount(payments.getAmount())
                .createdBy(payments.getCreatedBy())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .fromAccount(payments.getDebtor().getAccountNumber() != null && payments.getDebtor().getSortCode() != null
                        ? aesGcmUtil.encrypt(payments.getDebtor().getSortCode().replace("-", "") + payments.getDebtor().getAccountNumber())
                        : null
                )
                .toAccount(aesGcmUtil.encrypt(toAccountNumber))
                .build();
    }

    private void savePaymentDetails(String paymentId, PaymentRequest payments, String lbgJourneyId, String correlationId, Payments paymentsEntity) throws Exception {

        String paymentDetailsId = UUID.randomUUID().toString();

        PaymentDetails paymentDetails = PaymentDetails.builder()
                .paymentDetailsId(paymentDetailsId)
                .paymentId(paymentId)
                .paymentReq(aesGcmUtil.encrypt(this.objectMapper.writeValueAsString(payments)))
                .paymentRes(null)
                .createdBy(payments.getCreatedBy())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        saveEntity(() -> paymentDetailsRepo.save(paymentDetails), "PaymentDetails", paymentId, payments, paymentsEntity, lbgJourneyId, correlationId);
    }

    private void setHOAccountDetails(String lbgBrand, PaymentRequest payments, String lbgJourneyId, String correlationId, Payments paymentsEntity) throws Exception {
        Set<String> hoAccountNumbers = hoAccountsConfig.getAccountNumbersByBrand(lbgBrand);
        if (hoAccountNumbers.isEmpty() || hoAccountNumbers.stream().anyMatch(acc -> acc.length() < 14)) {
            log.error("HO Account Details are not available for lbgJourneyId: {}, correlationId: {}", lbgJourneyId, correlationId);
            auditService.sendAuditEventsForPaymentInitiationRequest(payments, paymentsEntity, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
            throw new PaymentsManagerException(ErrorStatus.NOT_FOUND.getCode(), "HO Account Details are not available", HttpStatus.NOT_FOUND);
        }
        if (SW_JOURNEY_ID.equals(lbgJourneyId)) {
            // For SW journey we validate the creditor sort-code + account-number against registered hoAccountNumbers.
            String sortCode = payments.getCreditor().getSortCode();
            String accountNumber = payments.getCreditor().getAccountNumber();
            if (sortCode == null || accountNumber == null) {
                log.error("Creditor sort code or account number is missing for SW journey lbgJourneyId: {}, correlationId: {}", lbgJourneyId, correlationId);
                auditService.sendAuditEventsForPaymentInitiationRequest(payments, paymentsEntity, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
                throw new PaymentsManagerException(ErrorStatus.BAD_REQUEST.getCode(), "Creditor sort code and account number are required", HttpStatus.NOT_FOUND);
            }
            String hoAccountNumber = sortCode.replaceAll("-", "") + accountNumber;
            if (!hoAccountNumbers.contains(hoAccountNumber)) {
                log.error("HO Account used as Creditor account for lbgJourneyId: {}, correlationId: {}", lbgJourneyId, correlationId);
                auditService.sendAuditEventsForPaymentInitiationRequest(payments, paymentsEntity, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200002);
                throw new PaymentsManagerException(ErrorStatus.BAD_REQUEST.getCode(), "HO Account cannot be used as Creditor account", HttpStatus.NOT_FOUND);
            } else {
                // For non-SW journey there is a single HO account number.
                String hoAccountDetails = hoAccountNumbers.iterator().next();
                payments.getCreditor().setSortCode(hoAccountDetails.substring(0, 2) + "-" + hoAccountDetails.substring(2, 4) + "-" + hoAccountDetails.substring(4, 6));
                payments.getCreditor().setAccountNumber(hoAccountDetails.substring(6, 14));
            }
        }
    }

    private void savePaymentHistory(String paymentId, PaymentRequest payments, String lbgJourneyId, String correlationId, Payments paymentsEntity) {
        PaymentHistory paymentHistory = PaymentHistory.builder()
                .paymentHistoryId(UUID.randomUUID().toString())
                .paymentId(paymentId)
                .status(PENDING_STATUS)
                .createdBy(payments.getCreatedBy())
                .createdAt(LocalDateTime.now())
                .build();
        saveEntity(() -> paymentHistoryRepo.save(paymentHistory), "PaymentHistory", paymentId, payments, paymentsEntity, lbgJourneyId, correlationId);

    }

    private <T> void saveEntity(Supplier<T> saveOperation, String entityName, String paymentId, PaymentRequest payments, Payments payments1, String lbgJourneyId, String correlationId) {
        try {
            saveOperation.get();
        } catch (Exception e) {
            log.error("Failed to save {} for paymentId: {}", entityName, paymentId, e);
            auditService.sendAuditEventsForPaymentInitiationRequest(payments, payments1, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200004);
            throw new PaymentsManagerException(ErrorStatus.INTERNAL_SERVER_ERROR.getCode(), "Failed to save" + entityName, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    private Map<String, Object> getEntitlementRequestHeaders(String userId, String correlationId) {
        Map<String, Object> headers = new HashMap<>();
        headers.put(HeaderConstants.X_CLIENT_ID, entitlementKeyConfiguration.getClientId());
        headers.put(HeaderConstants.X_LBG_CLIENT_SECRET, entitlementKeyConfiguration.getClientSecret());
        headers.put(HeaderConstants.X_LBG_INTERNAL_USER_ID, userId);
        headers.put(HeaderConstants.X_LBG_CORRELATION_ID, correlationId);
        return headers;
    }


    private boolean isValidStatus(String status) {
        Set<String> VALID_STATUSES = Set.of(SENT_STATUS, SETTLED_PAYEE_STATUS, SETTLED_PAYER_STATUS);
        return VALID_STATUSES.contains(status.toUpperCase());
    }

    private <T> T saveEntity(Supplier<T> saveOperation, String entityName, String entityId, Payments payment,
                             String lbgJourneyId, String correlationId) {
        try {
            return saveOperation.get();
        } catch (Exception e) {
            log.error("Failed to save {} for entityId: {}", entityName, entityId, e);
            String status = payment.getStatus();
            if (CANCELLED_STATUS.equalsIgnoreCase(status) || FAILED_STATUS.equalsIgnoreCase(status)) {
                auditService.sendAuditEventsForPaymentInitiationUnSuccessful(payment, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200004);
            } else {
                auditService.sendAuditEventsForPaymentInitiationSuccessful(payment, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200004);
            }
            throw new PaymentsManagerException(ErrorStatus.INTERNAL_SERVER_ERROR.getCode(),
                    "Failed to save" + entityName, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public String generatePaymentRequestUrlFallBack(String authorization, String lbgBrand, String lbgJourneyId, String correlationId, String lbgClientId, PaymentRequest payments, CallNotPermittedException ex) {
        log.error("Fallback method triggered for generatePaymentRequestUrl due to circuit breaker open: {}", ex.getMessage());
        String errorMessage = "service is down";
        auditService.sendAuditEventsForPaymentInitiationRequest(payments, null, lbgJourneyId, correlationId, ERROR, RETURN_CODE_200806);
        throw new CircuitBreakerOpenException(ErrorStatus.SERVICE_UNAVAILABLE.getCode(), errorMessage, HttpStatus.SERVICE_UNAVAILABLE);
    }

}