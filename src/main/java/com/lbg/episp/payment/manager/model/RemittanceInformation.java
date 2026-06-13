package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RemittanceInformation {

    @Schema(description = "Type of remittance information", example = "Invoice")
    @JsonProperty("type")
    private String type;

    @Schema (description = "Value of the remittance information", example = "INV12345")
    @JsonProperty("value")
    private String value;

}