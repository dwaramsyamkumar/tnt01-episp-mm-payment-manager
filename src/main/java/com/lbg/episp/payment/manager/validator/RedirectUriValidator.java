package com.lbg.episp.payment.manager.validator;

import com.lbg.episp.payment.manager.enums.JourneyId;
import com.lbg.episp.payment.manager.model.RequestContext;
import com.lbg.episp.payment.manager.web.RequestContextHolder;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class RedirectUriValidator implements ConstraintValidator<ValidRedirectUri, String>, InitializingBean {

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(RedirectUriValidator.class);

    private final RedirectUrlProperties properties;
    private Set<String> allowedValues;

    public RedirectUriValidator(RedirectUrlProperties properties) {
        this.properties = properties;
    }

    @Override
    public void initialize(ValidRedirectUri annotation) {
        String[] values = annotation.allowedValues();

        if (values.length > 0) {
            this.allowedValues = Arrays.stream(values).collect(Collectors.toSet());
        } else {
            this.allowedValues = Set.copyOf(properties.getRedirectUrls());
        }
    }

    @Override
    public void afterPropertiesSet() {
        if (properties.getRedirectUrls().isEmpty()) {
            throw new IllegalStateException("sw.redirect-urls must not be empty redirect URI validation whitelist is not configured");
        }
    }

    @Override
    public boolean isValid(String redirectUri, ConstraintValidatorContext context) {
        RequestContext requestContext = RequestContextHolder.get();
        String journeyId = requestContext != null ? requestContext.getJourneyId() : null;

        log.info("Journey Id in Validator {}", journeyId);

        boolean requiredForRequest = JourneyId.SW_RMI_AL16872.getJourneyId().equalsIgnoreCase(journeyId);

        if (!requiredForRequest) {
            return true;
        }
        if (redirectUri == null || redirectUri.isBlank()) {
            log.info("Redirect URI Validation failed for journey id: {} as it is null or blank", journeyId);
            return false;
        }
        String trimmedRedirectUri = redirectUri.trim();
        return allowedValues.contains(trimmedRedirectUri);
    }
}