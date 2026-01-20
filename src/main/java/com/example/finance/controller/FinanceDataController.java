package com.example.finance.controller;

import com.example.finance.service.FinanceDataStore;
import com.example.finance.strategy.FinanceDataStrategy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/finance/data")
public class FinanceDataController {

    private final Map<String, FinanceDataStrategy> strategyMap;
    private final FinanceDataStore dataStore;

    public FinanceDataController(List<FinanceDataStrategy> strategies, FinanceDataStore dataStore) {
        this.dataStore = dataStore;
        this.strategyMap = Map.ofEntries(
                strategies.stream()
                        .map(s -> Map.entry(s.getResourceType(), s))
                        .toArray(Map.Entry[]::new)
        );
    }

    @GetMapping("/{resourceType}")
    public ResponseEntity<?> getData(@PathVariable String resourceType) {
        FinanceDataStrategy strategy = strategyMap.get(resourceType);
        if (strategy == null) return ResponseEntity.notFound().build();
        
        return ResponseEntity.ok(strategy.getData(dataStore.getInternalMap()));
    }
}