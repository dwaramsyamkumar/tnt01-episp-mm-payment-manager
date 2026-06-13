package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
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
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentDataDebtor {

    @Schema(description = "Debtor name", example = "Jane Doe")
    private String holderName;

    @Schema (description = "Account number", example = "12345678")
    @NotNull(message = "Account number is mandatory")
    @Pattern(regexp = "\\d{8}", message = "Account number must be a 8-digit long number")
    private String accountNumber;

    @Pattern(regexp = "^\\d{2}-\\d{2}-\\d{2}$", message = "Sort code should be in the format 12-34-56")
    @NotNull(message = "Sort Code is mandatory")
    @Schema (description = "Sort code of the debtor", example = "65-43-21")
    private String sortCode;

    @Schema (description = "Account type", example = "Current Account")
    @NotNull(message = "Account type is mandatory")
    @Pattern(regexp = "^(Savings Account | Current Account|Virtual Client Money)$",
            message = "Account type must be either 'Savings Account',  'Current Account' or 'Virtual Client Money'")
    private String accountType;
}