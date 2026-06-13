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
@Schema(description = "Details about the error")
public class Error {

    @Schema(description = "Description of the error", example = "Invalid request")
    private String errorDescription;

    @Schema(description = "Message associated with the error", example = "The request parameters are invalid")
    private String message;

    @Schema(description = "Reason for the error", example = "InvalidParameters")
    private String errorReason;

    @Schema(description = "Tracking ID for the error", example = "abc123")
    private String trackingId;
    public boolean hasNonNullFields() {
        return errorDescription != null || message != null || trackingId != null || errorReason != null;

    }
}