package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

@Schema(description = "Details about the payment status response")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentStatusResponse {

    @Schema(description = "Unique identifier for the payment request", example = "req12345")
    @JsonProperty("id")
    @NonNull
    private String id;

    @Schema (description = "Status of the payment", example = "Completed")
    @JsonProperty("status")
    private String status;

    @Schema(description = "Message associated with the status", example = "Payment completed successfully")
    @JsonProperty("statusMessage")
    private String statusMessage;

    @Schema(description = "Creation timestamp of the payment status", example = "2023-10-01T12:00:00Z")
    @JsonProperty("created")
    private String created;

    @Schema (description = "Destination details")
    @JsonProperty("destination")
    private Destination destination;

    @Schema(description = "Last updated timestamp of the payment status", example = "2023-10-02T12:00:00Z")
    @JsonProperty("updated")
    private String updated;

    @Schema (description = "Amount of the payment", example = "100.50")
    @JsonProperty("amount")
    private BigDecimal amount;

    // @JsonProperty("consentId")
    // @Schema(type = "string", description = "Consent ID for the payment", example = "ttrt166778")
    //private String consentId;

    @Schema(description = "Currency of the payment", example = "GBP")
    @JsonProperty("currency")
    private String currency;

    @Schema (description = "Market for the payment", example = "US")
    @JsonProperty("market")
    private String market;

    @Schema (description = "Source message of the payment", example = "Payment for invoice 123")
    @JsonProperty("sourceMessage")
    private String sourceMessage;

    @Schema (description = "Recipient name", example = "John Doe")
    @JsonProperty("recipientName")
    private String recipientName;

    @Schema (description = "Payment scheme", example = "SEPA")
    @JsonProperty("paymentScheme")
    private String paymentScheme;

    @Schema (description = "Remittance information")
    @JsonProperty("remittanceInformation")
    private RemittanceInformation remittanceInformation;

    @Schema(description = "Recipient details")
    @JsonProperty("recipient")
    private Recipient recipient;

    @Schema(description = "Provider name", example = "ProviderX")
    @JsonProperty("providerName")
    private String providerName;

    @Schema (description = "Source details")
    @JsonProperty("source")
    private Source source;

    @Schema (description = "Meta information")
    @JsonProperty("metadata")
    private MetaData metadata;

    @Schema (description = "payment Manager Response")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("paymentManagerResponse")
    private TranformedPaymentStatusResponse paymentManagerResponse;
}