package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import com.fasterxml.jackson.annotation.JsonProperty;

import com.lbg.episp.payment.manager.enums.AccountType;

import com.lbg.episp.payment.manager.validator.IsEnum;

import com.lbg.episp.payment.manager.validator.ValidDebtor;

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
@Schema (description = "Details about the debtor")
@JsonInclude(JsonInclude.Include.NON_NULL)
@ValidDebtor
public class Debtor {

    @JsonProperty("accountNumber")
    @Schema(description = "Account number of the debtor", example = "12345678")
    @Pattern(regexp = "\\d{8}", message = "Account number must be a 8-digit long number")
    private String accountNumber;

    @JsonProperty("sortCode")
    @Pattern(regexp = "^\\d{2}-\\d{2}-\\d{2}$", message = "Sort code in the format 12-34-56")
    @Schema(description = "Sort code of the debtor", example = "65-43-21")
    private String sortCode;

    @JsonProperty("accountType")
    @Schema(description = "Type of the account", example = "Current Account")
    @Pattern (regexp = "Savings Account | Current Account", message = "Account type must be either 'SavingsAccount' or 'CurrentAccount'")
    private String accountType;

    @JsonProperty("providerName")
    @Schema(description = "Name of the provider", example = "Payment Provider")
    @NotNull(message = "provider name is mandatory")
    private String providerName;

    @JsonProperty("firstName")
    @Schema(description = "First name of the debtor", example = "John", hidden = true)
    private String firstName;

    @JsonProperty("lastName")
    @Schema (description = "Last name of the debtor", example = "Doe", hidden = true)
    private String lastName;
}