package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lbg.episp.payment.manager.constants.PatternConstants;
import com.lbg.episp.payment.manager.enums.Brand;
import com.lbg.episp.payment.manager.validator.IsEnum;
import com.lbg.episp.payment.manager.validator.NotBlankValidator;
import com.lbg.episp.payment.manager.validator.PatternValidator;
import com.lbg.episp.payment.manager.validator.SizeValidator;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RequestContext {

    @IsEnum(
            value = Brand.class,
            message = "{message.header.invalid.brand}",
            groups = NotBlankValidator.class)
    private Brand brand;

    @NotBlank(message = "{message.header.journey.id.blank}", groups = NotBlankValidator.class)
    @Size(min = 1,
            max = 40,
            message = "{message.header.journey.id.invalid.size}",
            groups = SizeValidator.class)

    @Pattern(regexp = PatternConstants.CLIENT_ID,
            message = "{message.header.journey.id.invalid.pattern}",
            groups = PatternValidator.class)

    private String journeyId;
    private String authorizationHeader;

    private String clientId;
    private String correlationId;

    private String partyId;

    public String infoLog() {
        return String.format("Brand:%s, JourneyId:%s", brand, journeyId);
    }

}