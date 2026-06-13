package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.lbg.episp.payment.manager.enums.JourneyScope;
import com.lbg.episp.payment.manager.validator.IsEnum;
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
@JsonIgnoreProperties (ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Initiation {

@Schema(type = "string", description = "Journey scope of the payment", example = "DSIP")
@NotNull(message = "Journey scope is mandatory")
@IsEnum(value = JourneyScope.class)
private String journeyScope;

@Schema(type = "string", description = "Provider code for the payment", example = "HFX")
@NotNull(message = "Provider code is mandatory")
private String providerCode;

@Schema(type = "string", description = "Provider key for the payment", example = "uk-demobank-open-banking-redirect")
@NotNull(message = "Provider key is mandatory")
private String providerKey;

@Schema(type = "string", description = "Device details that initiated the payment", example = "Pixel 7 Pro Android 14")
@NotNull(message = "Created by is mandatory")
private String createdBy;

@Pattern(regexp = "^[a-zA-Z0-9]{0,18}$", message = "Reference must be up to 18 characters and contain only letters, numbers, spaces, or hyphens.")
@Schema(type = "string", description = "Reference for the navment", example = "Invoice123")
@NotNull(message = "Reference is mandatory")
private String reference;
}