package com.example.finance.strategy;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class SupportedCurrenciesStrategy implements FinanceDataStrategy {

    @Override
    public String getResourceType() {
        return "supported_currencies";
    }

    @Override
    public void fetchAndStoreData(WebClient client, Map<String, Object> store) {
        // Kita ubah JsonNode menjadi Map<String, String> agar lebih sederhana
        Map<String, String> response = client.get()
                .uri("/currencies")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, String>>() {})
                .block();
        
        if (response != null) {
            store.put(getResourceType(), response);
        }
    }
}