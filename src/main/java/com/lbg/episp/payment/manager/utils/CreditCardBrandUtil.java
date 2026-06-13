package com.lbg.episp.payment.manager.utils;

import java.util.HashMap;
import java.util.Map;

public class CreditCardBrandUtil {

    private static final Map<String, String> BRAND_MAP = new HashMap<>();
    //CSEOB-50327: Using Mastercard for LTB, MBN, and BOS, HAL, as per the requirements provided by the business team.
    static {
        BRAND_MAP.put("LTB", "Lloyds Standard Mastercard");
        BRAND_MAP.put("BOS", "Bank of Scotland Credit Card");
        BRAND_MAP.put("HAL", "Halifax Credit Card");
        BRAND_MAP.put("MBN", "MBNA Mastercard");
    }
    /**
     * Returns the recipient name (brand) for the given seller legal entity code.
     *
     * @param sellerLegalEntityCode the code from entitlements
     * @return the brand recipient name, or null if not found
     */

    public static String getRecipientNameForSellerLegalEntityCode(String sellerLegalEntityCode) {
        return BRAND_MAP.get(sellerLegalEntityCode);
    }
}