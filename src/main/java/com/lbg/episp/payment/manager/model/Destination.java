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
@Schema(description = "Details about the transaction")
public class Destination {

@Schema (description = "Account number of the destination", example = "98765432")
private String accountNumber;

@Schema (description = "Type of the destination", example = "Business")
private String type;

}