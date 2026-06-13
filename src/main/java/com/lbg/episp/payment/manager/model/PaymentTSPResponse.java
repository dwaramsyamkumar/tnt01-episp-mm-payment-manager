package com.lbg.episp.payment.manager.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentTSPResponse {

    private String id;
    private ArrayList<Destination> destinations;
    private BigDecimal amount;
    private String currency;
    private String market;
    private String sourceMessage;
    private String recipientName;
    private RemittanceInformation remittanceInformation;
    private Recipient recipient;
    private String paymentScheme;
    private String internalUseOnly;
    private MetaData metadata;
    private String redirectUrl;

}