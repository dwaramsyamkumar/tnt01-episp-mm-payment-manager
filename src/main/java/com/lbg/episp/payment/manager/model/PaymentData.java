package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import com.lbg.episp.payment.manager.validator.ValidRedirectUri;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties (ignoreUnknown = true)
public class PaymentData {

@Schema (type = "object", description = "Amount details")
@NotNull(message = "Amount details are mandatory")
@Valid
private Amount amount;

@Schema (type = "object", description = "Initiation details")
@NotNull(message = "Initiation details are mandatory")
@Valid
private Initiation initiation;

@Schema(type = "object", description = "Creditor details")
@NotNull(message = "Creditor details are mandatory")
@Valid
private PaymentDataCreditor creditor;

@Schema(type = "object", description = "Debtor details", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
@Valid
private PaymentDataDebtor debtor;

@Schema(type = "string", description = "Redirect URI for the payment", example = "https://example.com/callback", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
@ValidRedirectUri
private String redirectUri;

@Schema(type = "string", description = "Optional state parameter", example = "abc123", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
private String state;
}