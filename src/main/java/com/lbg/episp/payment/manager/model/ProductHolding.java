package com.lbg.episp.payment.manager.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductHolding {

    private Integer productHeldInternalId;
    private String productHeldExternalId;
    private Integer productType;
    private String accountType;
    private String productHeldOpenDate;
    private String productHeldExternalSystemId;
    private String productHeldCloseDate;
    private String amendmentEffectiveDate;
    private String productHeldStatusCode;
    private String sellerLegalEntityCode;
    private String productHeldRoleCode;
    private String primaryRoleIndicator;
    private String accountName;

}