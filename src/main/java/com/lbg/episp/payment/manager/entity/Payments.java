package com.lbg.episp.payment.manager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Payments {

    @Id
    @Column(name = "payment_id")
    private String paymentId;

    @Column(name = "consent_id")
    private String consentId;

    @Column(name = "journey_id")
    private String journeyId;

    @Column(name = "ext_payment_id")
    private String extPaymentId;

    @Column(name = "journey_scope")
    private String journeyScope;

    @Column(name = "to_account_type")
    private String toAccountType;

    @Column(name = "from_account_type")
    private String fromAccountType;

    @Column(name = "party_id")
    private String partyId;

    @Column(name = "brand_code")
    private String brandCode;

    @Column(name = "provider_code")
    private String providerCode;

    @Column(name = "remittance_details")
    private String remittanceDetails;

    @Column(name = "from_account")
    private String fromAccount;

    @Column(name = "to_account")
    private String toAccount;

    @Column(name = "amount")
    private BigDecimal amount;

    @Column(name = "status")
    private String status;

    @Column(name = "status_message")
    private String statusMessage;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}