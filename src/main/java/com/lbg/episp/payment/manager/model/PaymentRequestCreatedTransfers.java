package com.lbg.episp.payment.manager.model;

import lombok.AllArgsConstructor;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestCreatedTransfers {

private Destination destination;
private Integer amount;
private String currency;
private String market;
private String recipientName;
private String sourceñessage;
private RemittanceInformation remittanceInformation;
private String providerName;
private String status;
private String statusMessage;
private String created;
private String updated;
}