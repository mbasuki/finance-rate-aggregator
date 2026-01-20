package com.example.finance.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ConfigRegistration {

    @Bean
    public WebClientFactoryBean webClientFactoryBean(FinanceApiConfig config) {
        return new WebClientFactoryBean(config.getBaseUrl());
    }

    @Bean
    public WebClient webClient(WebClientFactoryBean factoryBean) throws Exception {
        return factoryBean.getObject();
    }
}