package com.example.finance.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "frankfurter.api")
public class FinanceApiConfig {
    
    private String baseUrl;

    // Kita tulis getter dan setter secara manual agar tidak error
    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }
}