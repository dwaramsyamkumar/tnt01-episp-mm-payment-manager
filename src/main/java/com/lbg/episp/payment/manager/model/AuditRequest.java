package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import com.fasterxml.jackson.annotation.JsonProperty;

import com.lbg.episp.payment.manager.constants.PatternConstants;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;

import java.time.ZonedDateTime;

import java.util.List;

import lombok.AllArgsConstructor;

import lombok.Data;

import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AuditRequest {

    @JsonProperty("AuditDate")
    @JsonFormat(pattern = PatternConstants.DATE_FORMAT_UTC, timezone = "UTC")
    @Schema(type = "string", example = "2024-09-06T14:28:15Z")
    @NotNull
    private ZonedDateTime auditDate;

    @JsonProperty("Code")
    @NotNull
    private String code;

    @JsonProperty("Text")
    @NotNull
    private String text;

    @JsonProperty("ReturnCode")
    @NotNull
    private String returnCode;

    @JsonProperty("Attributes")
    private List<AuditEventAttribute> attributes;
    @JsonProperty("PartyId")
    @Schema(hidden = true)
    private String partyId;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AuditEventAttribute {
        @JsonProperty("Key")
        @NotNull
        private String key;

        @JsonProperty("Value")
        @NotNull
        private String value;
    }
}