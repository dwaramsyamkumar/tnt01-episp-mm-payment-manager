package com.lbg.episp.payment.manager.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.util.Arrays;

public enum AccountType {
    CURRENT_ACCOUNT("Current Account"),
    SAVINGS_ACCOUNT("Savings Account"),
    MONTHLY_SAVINGS_ACCOUNT("Monthly Savings Account"),
    CREDIT_CARD("Credit Card"),
    VIRTUAL_CLIENT_MONEY("Virtual - Client Money");

    private final String description;

    AccountType(String description) {
        this.description = description;
    }

    @JsonValue
    public String getDescription() {
        return description;
    }
    /*@JsonCreator
    public static AccountType fromString(String value) {
        return Arrays.stream(AccountType.values())
                .filter(accountType -> accountType.getDescription().equalsIgnoreCase(value.trim()))
                .findFirst()
                .orElseThrow(() -> new HttpMessageNotReadableException(
                        "Invalid account type: '" + value + "'. Accepted values are:"
        + Arrays.toString(Arrays.stream(AccountType.values())
                .map(AccountType::getDescription)
                .toArray(String[]::new))));
    }*/
    @JsonCreator
    public static AccountType fromString(String value) {
        return Arrays.stream(AccountType.values())
                .filter(accountType -> accountType.getDescription().equalsIgnoreCase(value.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid account type: '" + value + "'. Accepted values are: "
                                + Arrays.toString(Arrays.stream(AccountType.values())
                                .map(AccountType::getDescription)
                                .toArray(String[]::new))
                ));
    }
}