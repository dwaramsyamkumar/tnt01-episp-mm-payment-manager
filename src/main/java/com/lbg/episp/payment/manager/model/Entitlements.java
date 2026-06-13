package com.lbg.episp.payment.manager.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Entitlements {
    private String partyId;
    private Integer masterPartyId;
    private Integer externalSystemId;
    private String deliveryChannelUserLoginId;
    private String deliveryChannelUserRoleCode;
    private String deliveryChannelTypeCode;
    private String deliveryChannelUserTypeCode;
    private Integer mandateProductId;
    private String amendmentStatusCode;
    // private Product
    private List<ProductHolding> productHoldings;
    private String mandateRuleAmount;
    private String mandateRuleAmountIndicator;
    private String mandateRuleTypeCode;
    private String mandateRuleSubTypeCode;
    private String partyRuleTypeCode;
    private String partySubTypeCode;
    private String partyRuleNumberOfApprovers;
    private String mandateRuleIndicator;
    private String partyRuleIndicator;
}
