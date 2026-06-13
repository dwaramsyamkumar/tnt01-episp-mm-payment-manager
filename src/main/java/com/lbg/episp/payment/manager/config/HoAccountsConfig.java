package com.lbg.episp.payment.manager.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
@ConfigurationProperties(prefix = "brand")
public class HoAccountsConfig {

    private Map<String, String> hoAccounts;

    public Map<String, String> getHoAccounts() {
        return hoAccounts;
    }

    public void setHoAccounts(Map<String, String> hoAccounts) {
        this.hoAccounts = hoAccounts;
    }

    public String getAccountNumberByBrand(String brand) {
        return hoAccounts.get(brand);
    }

    public Set<String> getAccountNumbersByBrand(String brand) {
        String value = hoAccounts.get(brand);
        if (value == null || value.isBlank()) {
            return Collections.emptySet();
        }
        return Arrays.stream(value.split(";"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toSet());
    }
}