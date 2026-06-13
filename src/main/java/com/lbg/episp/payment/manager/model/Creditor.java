package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lbg.episp.payment.manager.enums.AccountType;
import com.lbg.episp.payment.manager.validator.ValidCreditor;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Details about the creditor")
@ValidCreditor
public class Creditor {
    @JsonProperty("accountNumber")
    @Schema (description = "Account number of the creditor", example = "78901234")
    private String accountNumber;

    @JsonProperty("sortCode")
    @Schema (description = "Sort code of the creditor", example = "12-34-56")
    private String sortCode;

    @JsonProperty("accountType")
    @Schema(description = "Type of the account", example = "Current Account")
    private AccountType accountType;
}
