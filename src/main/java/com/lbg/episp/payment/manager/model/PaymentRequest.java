package com.lbg.episp.payment.manager.model;

import com.lbg.episp.payment.manager.enums.JourneyScope;
import com.lbg.episp.payment.manager.validator.IsEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Details about the payment request")
public class PaymentRequest {

    @DecimalMin(value = "0.01", message = "Amount must be at least 0.01")
    @DecimalMax(value = "25000.00", message = "Amount must be at most 25000.00")
    @Schema(type = "number", description = "Amount of the payment", example = "100.50")
    @NotNull(message = "Amount is mandatory")
    private BigDecimal amount;

    public void setAmount(BigDecimal amount) {
        if (amount != null && amount.scale() > 2) {
            throw new IllegalArgumentException("Amount must have up to two decimal places");
        }
        this.amount = amount;
    }

    @Schema(type = "string", description = "Journey scope of the payment", example = "DSIP")
    @NotNull(message = "Journey scope is mandatory")
    @IsEnum(value = JourneyScope.class)
    private JourneyScope journeyScope;

    @Schema(type = "string", description = "Provider code for the payment", example = "HFX")
    @NotNull(message = "Provider code is mandatory")
    private String providerCode;

    @Schema(type = "string", description = "Details about who created the payment", example = "Device details")
    @NotNull(message = "Created by is mandatory")
    private String createdBy;

    // regex expression is valid as its allowing alphanumeric characters, spaces and hyphens, and limits the length to 18 characters
    @Pattern(regexp = "^[a-zA-Z0-9 -] {0,18}$", message = "Reference must be at most 18 characters long")
    @Schema(type = "string", description = "Reference for the payment", example = "Invoice123")
    private String reference;

    @Schema(type = "string", description = "Name of the recipient", example = "John Doe", hidden = true)
    private String recipientName;

    @Schema(type = "object", description = "Creditor details")
    @NotNull(message = "Creditor details are mandatory")
    @Valid
    private Creditor creditor;

    @Schema(type = "object", description = "Debtor details")
    @NotNull(message = "Debtor details are mandatory")
    @Valid
    private Debtor debtor;

    @Schema(type = "object", description = "Metadata information", hidden = true)
    private MetaData metadata;

    // will handle the redirectUri is mandatory for SW journey in Swagger file by making it mandatory
    @Schema(type = "string", description = "Redirect URI for the payment", example = "https://example.com/callback", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String redirectUri;

    // state is an option parameter for SW journey
    @Schema(type = "string", description = "Optional state parameter", example = "abc123", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String state;

}