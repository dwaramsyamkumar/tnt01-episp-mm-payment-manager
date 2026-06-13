package com.lbg.episp.payment.manager.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Amount {

@Schema(description = "Currency code", example = "6BP", allowableValues = {"GBP"})
@NotNull(message = "Currency is mandatory")
@Pattern(regexp = "^GBP$", message = "Only 'GBP' is allowed as currency")
private String currency;

@Schema(type = "number", description = "Amount value of the payment", example = "100.50")
@NotNull(message = "Amount value is mandatory")
@Digits(integer = 8, fraction = 2, message = "Amount must have up to two decimal places")
@DecimalMin(value = "0.01", message = "Amount must be at least 0.01")
@DecimalMax(value = "25000.00", message = "Amount must be at most 25000.00")
private BigDecimal value;

}