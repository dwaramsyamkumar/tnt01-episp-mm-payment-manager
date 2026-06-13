package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

@Data

@Builder

@NoArgsConstructor

@AllArgsConstructor

@JsonPropertyOrder({

        "paymentRequestId",

        "status",

        "statusMessage",

        "created",

        "updated",

        "amount",

        "debtor",

        "creditor",

        "error"

})

public class TranformedPaymentDataStatusResponse {

    @NonNull
    private String paymentRequestId;
    private String status;
    private String statusMessage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String created;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String updated;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Error error;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Amount amount;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("debtor")
    private PaymentDataDebtor paymentDataDebtor;

    @JsonInclude(JsonInclude.Include.NON_NULL) @JsonProperty("creditor")
    private PaymentDataCreditor paymentDataCreditor;

}