package com.lbg.episp.payment.manager.validator;

import jakarta.annotation.PostConstruct;

import lombok.Getter;
import lombok.Setter;

import org.slf4j.LoggerFactory;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Component
@ConfigurationProperties(prefix = "sw")
public class RedirectUrlProperties {
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(RedirectUrlProperties.class);
    private List<String> redirectUrls = new ArrayList<>();

    @PostConstruct
    void logLoadedRedirectUrls() {
        log.info("SW redirect URLs loaded from configuration: {}",
                redirectUrls);
    }
}