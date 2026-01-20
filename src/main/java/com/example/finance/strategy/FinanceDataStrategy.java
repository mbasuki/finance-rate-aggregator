package com.example.finance.strategy;

import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

public interface FinanceDataStrategy {
    String getResourceType();
    void fetchAndStoreData(WebClient client, Map<String, Object> store);
    default Object getData(Map<String, Object> store) {
        return store.get(getResourceType());
    }
}