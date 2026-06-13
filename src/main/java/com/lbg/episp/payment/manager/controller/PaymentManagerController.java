package com.lbg.episp.payment.manager.controller;

import com.lbg.episp.payment.manager.constants.HeaderConstants;
import com.lbg.episp.payment.manager.enums.Brand;
import com.lbg.episp.payment.manager.enums.JourneyId;
import com.lbg.episp.payment.manager.model.PaymentRequest;
import com.lbg.episp.payment.manager.service.PaymentManagerService;
import com.lbg.episp.payment.manager.service.ProductService;
import com.lbg.episp.payment.manager.validator.IsEnum;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

import static com.lbg.episp.payment.manager.constants.OpenApiConstants.*;

@Slf4j
@Validated
@RestController
@RequestMapping("/episp-moneymovement/ob-payments/v1")
@OpenAPIDefinition(info = @Info(title = API_TITLE, version = API_VERSION, description = API_DESCRIPTION))
public class PaymentManagerController {

private final ProductService productService;
private final PaymentManagerService paymentManagerService;

    public PaymentManagerController(ProductService productService, PaymentManagerService paymentManagerService) {
        this.productService = productService;
        this.paymentManagerService = paymentManagerService;
    }

    @ResponseStatus(HttpStatus.OK)
    @Operation(description = PAYMENT_REQUEST_URL_DESC, summary = "Generate Payment Request")
    @PostMapping(value = "/payment-creation-request", produces = {"application/json; charset=utf-8", "application/json"},
                 consumes = {"application/json"})
    @ApiResponse(responseCode = "200", description = "Successful Operation",
            content = @Content(mediaType = "application/json", examples = @ExampleObject(PAYMENT_RESPONSE_EXAMPLE)))
    public ResponseEntity<Map<String, Object>> generatePaymentRequestUrl(@Parameter(description = HeaderConstants.AUTHORIZATION_DESC, example = HeaderConstants.AUTHORIZATION_EXAMPLE)
                                                                             @RequestHeader(HeaderConstants.AUTHORIZATION) @NotBlank String authorization,
                                                                         @Parameter (description = HeaderConstants.BRAND_DESC, example = HeaderConstants.BRAND_EXAMPLE)
                                                                             @Schema(type = "string", allowableValues = {"LYDS", "BOS", "HFX", "MBN"})
                                                                             @RequestHeader(value = HeaderConstants.X_BRAND) @NotNull @IsEnum(value = Brand.class) Brand lbgBrand,
                                                                         @Parameter(description = HeaderConstants.JOURNEY_ID_DESC, example = HeaderConstants.JOURNEY_ID_EXAMPLE)
                                                                             @RequestHeader(HeaderConstants.X_JOURNEY_ID) @NotNull @IsEnum(value = JourneyId.class) JourneyId lbgJourneyId,
                                                                         @Parameter (description = HeaderConstants.CORELATION_ID_DESC, example = HeaderConstants.CORELATION_ID_EXAMPLE)
                                                                             @RequestHeader (HeaderConstants.X_LBG_CORRELATION_ID) @NotBlank String correlationId,
                                                                         @Parameter(description = HeaderConstants.CLIENT_ID_DESC, example = HeaderConstants.CLIENT_ID_EXAMPLE)
                                                                             @RequestHeader(value = HeaderConstants.X_CLIENT_ID, required = false) String lbgClientId,
                                                                         @Valid @RequestBody PaymentRequest payment) throws Exception {

        log.info("Entering generatePaymentRequestUrl controller method");
        log.info("Brand-" + lbgBrand.name());
        String response = paymentManagerService.generatePaymentRequestUrl(authorization, lbgBrand.name(), lbgJourneyId.name(), correlationId, lbgClientId, payment);
        Map<String, Object> res = new HashMap<>();
        res.put("redirectUrl", response);
        log.info("Exiting generatePaymentRequestUrl controller method");
        return new ResponseEntity<>(res, HttpStatus.OK);
    }
}