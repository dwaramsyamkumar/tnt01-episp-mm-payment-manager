package com.lbg.episp.payment.manager.model;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;

import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(
        description = "Creditor payment data",
        requiredProperties = {"holderName", "accountNumber", "sortCode", "accountType"}
)

public class PaymentDataCreditor {

    @Schema(description = "Creditor name", example = "John Doe")
    @NotNull(message = "Creditor name is mandatory")
    private String holderName;

    @Schema(description = "Account number", example = "12345678")
    @NotNull(message = "Account number is mandatory")
    @Pattern(regexp = "\\d{8}", message = "Account number must be a 8-digit long number")
    private String accountNumber;

    @Schema(description = "Sort code", example = "12-34-56")
    @NotNull(message = "Sort code is mandatory")
    @Pattern(regexp = "^\\d{2}-\\d{2}-\\d{2}$", message = "Sort code should be in the format 12-34-56")
    private String sortCode;

    @Schema(description = "Account type", example = "Current Account")
    @NotNull(message = "Account type is mandatory")
    @Pattern(
            regexp = "^(Savings Account | Current Account Virtual Client Money)$",
            message = "Account type must be either 'Savings Account', 'Current Account' or 'Virtual Client Money'"
    )
    private String accountType;
}
