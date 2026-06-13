package com.lbg.episp.payment.manager.model;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema (description = "Details about the meta data")
public class MetaData {

    @Schema (description = "ID of the payment", example = "1234567890", hidden = true)
    private String paymentId;

}