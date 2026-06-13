package com.lbg.episp.payment.manager.exception;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY;
import static com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NONE;
import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;
import lombok.*;
import org.springframework.util.CollectionUtils;

@JsonIgnoreProperties
@JsonInclude(NON_NULL)
@JsonTypeInfo(include = PROPERTY, use = NONE)
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ErrorData {

    private int httpCode;
    private String httpMessage;

    @JsonProperty(value = "errors", required = true)
    @NotNull
    private List<Error> errors = new ArrayList<>();

    @JsonInclude (NON_NULL)
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Error {

        @JsonProperty("code")
        @NotNull
        @Schema (example = "EAISP_API_ERR_400_01")
        private String code;

        @JsonProperty("message")
        @NotNull
        @Schema (example = "Header x-lbg-brand must not be null")
        private String message;

        @JsonProperty("reasonCode")
        @Schema (example = "Reason Code")
        private String reasonCode;

        public Error(String errorCode, String errorMessage) {

            this.code = errorCode;
            this.message = errorMessage;

        }
    }
    @JsonIgnore
    public String getErrorMessage() {
        if (!CollectionUtils.isEmpty(errors)) {
            return errors.get(0).getMessage();
        } else return null;
    }
}