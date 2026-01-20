package com.example.finance.strategy;

import com.example.finance.dto.FrankfurterLatestResponse;
import com.example.finance.model.LatestIdrRatesData;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

@Component
public class LatestIdrRatesStrategy implements FinanceDataStrategy {

    @Value("${github.username}")
    private String githubUsername;

    @Override
    public String getResourceType() {
        return "latest_idr_rates";
    }

    @Override
    public void fetchAndStoreData(WebClient client, Map<String, Object> store) {
        FrankfurterLatestResponse response = client.get()
                .uri("/latest?base=IDR")
                .retrieve()
                .bodyToMono(FrankfurterLatestResponse.class)
                .block();

        // PERHATIKAN DI SINI: Ganti getRates() jadi .rates
        if (response != null && response.rates != null) {
            Double rateUsd = response.rates.get("USD");
            Double spread = calculateSpread(rateUsd);
            
            LatestIdrRatesData enrichedData = new LatestIdrRatesData(
                response.base, // Ganti getBase() jadi .base
                response.date, // Ganti getDate() jadi .date
                response.rates, // Ganti getRates() jadi .rates
                spread
            );
            store.put(getResourceType(), enrichedData);
        }
    }

    private Double calculateSpread(Double rateUsd) {
        int sum = githubUsername.chars().sum(); 
        double spreadFactor = (sum % 1000) / 100000.0;
        if (rateUsd == null || rateUsd == 0) return 0.0;
        return (1 / rateUsd) * (1 + spreadFactor);
    }
}