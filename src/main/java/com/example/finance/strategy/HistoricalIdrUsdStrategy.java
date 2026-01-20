package com.example.finance.strategy;

import com.example.finance.dto.FrankfurterHistoricalResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map; // <--- BARIS INI SANGAT PENTING

@Component
public class HistoricalIdrUsdStrategy implements FinanceDataStrategy {
    
    @Override
    public String getResourceType() {
        return "historical_idr_usd";
    }

    @Override
    public void fetchAndStoreData(WebClient client, Map<String, Object> store) {
        // ... kode di bawah biarkan seperti semula ...
        FrankfurterHistoricalResponse response = client.get()
                .uri("/2024-01-01..2024-01-05?from=IDR&to=USD")
                .retrieve()
                .bodyToMono(FrankfurterHistoricalResponse.class)
                .block();
        if (response != null) store.put(getResourceType(), response);
    }
}