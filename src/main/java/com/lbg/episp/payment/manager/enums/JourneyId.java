package com.lbg.episp.payment.manager.enums;

import lombok.Getter;

@Getter
public enum JourneyId {
    EPISP_MM_AGG_AL08439("EPISP_MM_AGG_AL08439", false),
    EPISP_PAYCCPISP_AL12554("EPISP_PAYCCPISP_AL12554", false),
    EPISP_MM_JOB_MANAGER_001("EPISP_MM_JOB_MANAGER_001", true),
    EPISP_Savings_AL17807("EPISP_Savings_AL17807", true),
    SW_RMI_AL16872("SW_RMI_AL16872", false),
    EPISP_PSA_3DOTMENU("EPISP_PSA_3D0TMENU", true),
    EPISP_PCA_3D0TMENU("EPISP_PCA_3DOTMENU", true);

    private final String journeyId;

    public boolean isSkipEntitlementValidation() {
        return skipEntitlementValidation;
    }

    private final boolean skipEntitlementValidation;

    JourneyId(String journeyId, boolean skipEntitlementValidation) {
        this.journeyId = journeyId;
        this.skipEntitlementValidation = skipEntitlementValidation;

    }

    public String getJourneyId() {
        return journeyId;

    }

    public static boolean getFlagByJourneyId(String journeyId) {
        for (JourneyId jc : values()) {
            if (jc.getJourneyId().equalsIgnoreCase(journeyId)) {
                return jc.isSkipEntitlementValidation();
            }
        }
        return false;

    }
}