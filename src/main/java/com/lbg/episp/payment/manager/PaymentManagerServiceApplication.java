package com.lbg.episp.payment.manager;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import org.modelmapper.ModelMapper;
import com.lbg.episp.payment.manager.config.PGAdapter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.EnableAsync;

import javax.annotation.PreDestroy;

@SpringBootApplication
@EnableAsync
public class PaymentManagerServiceApplication {

    private static PGAdapter pgAdapter;

    public static void main(String[] args) {

        SpringApplication app = new SpringApplication(PaymentManagerServiceApplication.class);

        app.addInitializers(
                applicationContext -> {
                    String pgAdapterEnable =
                            applicationContext
                                    .getEnvironment()
                                    .getProperty("pgadapter.enable", "false");
                    if (Boolean.parseBoolean(pgAdapterEnable)) {
                        pgAdapter = new PGAdapter();
                    }
                });
        app.run(args);
    }

    @Bean
    public ModelMapper getModelMapper() {
        return new ModelMapper();
    }

    @Bean
    @Primary
    @Qualifier("strictObjectMapper")
    public ObjectMapper getObjectMapper() {
        return new ObjectMapper()
                .enable(JsonParser.Feature.STRICT_DUPLICATE_DETECTION)
                .registerModule(new JavaTimeModule());
    }

    @Bean
    @Qualifier("lenientObjectMapper")
    public ObjectMapper getLenientObjectMapper() {
        return new ObjectMapper()
                .enable(JsonParser.Feature.STRICT_DUPLICATE_DETECTION)
                .registerModule(new JavaTimeModule())
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    @PreDestroy
    public void onExit() {
        pgAdapter.stopPGAdapter();
    }

}