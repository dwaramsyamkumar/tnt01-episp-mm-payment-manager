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
"error"
})

public class TranformedPaymentStatusResponse {

    @JsonProperty("paymentRequestId")
    @NonNull
    private String paymentRequestId;

    @JsonProperty("status")
    private String status;

    @JsonProperty("statusMessage")
    private String statusMessage;

    @JsonInclude
    @JsonProperty("created")
    private String created;

    @JsonProperty("destination")
    private Destination destination;

    @JsonInclude
    @JsonProperty("updated")
    private String updated;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Error error;


}