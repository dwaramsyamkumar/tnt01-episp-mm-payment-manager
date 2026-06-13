package com.lbg.episp.payment.manager.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Builder

@NoArgsConstructor

@Schema(description = "Details about the address")

@AllArgsConstructor

public class Address {

    @Schema(description = "City name", example = "London")
    private String city;

    @Schema(description = "Country code", example = "GB")
    private String countryCode;

    @Schema(description = "Flat number", example = "108")
    private String flatNumber;

    @Schema(description = "Postal code", example = "SW1A 1AA")
    private String postCode;

    @Schema(description = "Region or state", example = "Greater London")
    private String region;

    @Schema(description = "Street name", example = "Downing Street")
    private String streetName;

    @Schema(description = "Street number", example = "10")
    private String streetNumber;


}

