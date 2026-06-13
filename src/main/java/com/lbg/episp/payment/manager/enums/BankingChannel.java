package com.lbg.episp.payment.manager.enums;

import java.util.Arrays;

public enum BankingChannel {
    IBL("Internet Banking Lloyds", "LYDS", "48716", "LTB"),
    IBS("Internet Banking Scotland", "BOS", "12213", "BOS"),
    IBM("Internet Banking MBN", "MBN", "57123", "MBN"),
    IBH("Internet Banking Halifax", "HFX", "12214", "HAL");

    private final String meaning;

    private final String brand;

    public String getOutletId() {
        return outletId;
    }

    private final String outletId;

    public String getSellerLegalEntityCode() {
        return sellerLegalEntityCode;
    }

    private final String sellerLegalEntityCode;

    BankingChannel(String meaning, String brand, String outletId, String sellerLegalEntityCode) {
        this.meaning = meaning;
        this.brand = brand;
        this.outletId = outletId;
        this.sellerLegalEntityCode = sellerLegalEntityCode;

    }

    public String getMeaning() {
        return meaning;
    }

    public String getBrand() {
        return brand;
    }

    public static boolean isValidChannel(String brand, String deliveryChannelTypeCode) {
        return Arrays.stream(values())
                .anyMatch(channel -> channel.getBrand().equals(brand) &&
                        channel.name().equals(deliveryChannelTypeCode));
    }

    public static String getOcisOutletId(String brand) {
        return Arrays.stream(values())
                .filter(channel -> channel.getBrand().equals(brand))
                .map(BankingChannel::getOutletId)
                .findFirst()
                .orElse(null);
    }

    public static String getChannelNameFromBrand(String brand) {
        return Arrays.stream(values())
                .filter(channel -> channel.getBrand().equals(brand))
                .map(BankingChannel::name)
                .findFirst()
                .orElse(null);
    }

    public static boolean isValidEntityCode(String deliveryChannelTypeCode, String sellerLegalEntityCode) {
        return Arrays.stream(values())
                .anyMatch(channel -> channel.name().equals(deliveryChannelTypeCode)
                        && channel.getSellerLegalEntityCode().equals(sellerLegalEntityCode));
    }
}

