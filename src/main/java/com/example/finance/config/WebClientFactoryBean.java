package com.example.finance.config;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.web.reactive.function.client.WebClient;

public class WebClientFactoryBean implements FactoryBean<WebClient> {

    private final String baseUrl;

    public WebClientFactoryBean(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    @Override
    public WebClient getObject() {
        return WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Override
    public Class<?> getObjectType() {
        return WebClient.class;
    }
}