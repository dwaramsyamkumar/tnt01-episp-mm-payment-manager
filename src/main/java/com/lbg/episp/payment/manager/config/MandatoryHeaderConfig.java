package com.lbg.episp.payment.manager.config;

import com.lbg.episp.payment.manager.constants.HeaderConstants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Configuration
public class MandatoryHeaderConfig {
    @Bean
    public Set<String> mandatoryHeaders() {
        String[] headers = new String[]{HeaderConstants.AUTHORIZATION, HeaderConstants.X_BRAND, HeaderConstants.X_JOURNEY_ID, HeaderConstants.X_LBG_CORRELATION_ID};
        return new HashSet<>(Arrays.asList(headers));
    }
}