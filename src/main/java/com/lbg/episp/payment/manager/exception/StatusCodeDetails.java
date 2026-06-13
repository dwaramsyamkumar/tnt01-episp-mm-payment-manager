package com.lbg.episp.payment.manager.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema (description = "Details about the status code", requiredProperties = {"code", "reasonCode", "message"})
public class StatusCodeDetails {

@Schema (description = "Status code", example = "484")
private String code;

@Schema (description = "Reason code", example = "NOT_FOUND")
private String reasonCode;

@Schema (description = "Message describing the status", example = "Resource not found")
private String message;
}