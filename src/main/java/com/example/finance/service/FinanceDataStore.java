package com.example.finance.service;

import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class FinanceDataStore {
    private Map<String, Object> store;

    public void initializeStore(Map<String, Object> data) {
        this.store = Map.copyOf(data);
    }

    public Object get(String key) {
        return store.get(key);
    }

    public Map<String, Object> getInternalMap() {
        return store;
    }
}