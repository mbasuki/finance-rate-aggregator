package com.example.finance.runner;

import com.example.finance.service.FinanceDataStore;
import com.example.finance.strategy.FinanceDataStrategy;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class DataInitializerRunner implements ApplicationRunner {

    private final WebClient webClient;
    private final List<FinanceDataStrategy> strategies;
    private final FinanceDataStore dataStore;

    public DataInitializerRunner(WebClient webClient, List<FinanceDataStrategy> strategies, FinanceDataStore dataStore) {
        this.webClient = webClient;
        this.strategies = strategies;
        this.dataStore = dataStore;
    }

    @Override
    public void run(ApplicationArguments args) {
        System.out.println(">>> Mulai download data dari API...");
        Map<String, Object> tempStore = new HashMap<>();
        for (FinanceDataStrategy strategy : strategies) {
            try {
                strategy.fetchAndStoreData(webClient, tempStore);
                System.out.println("Data " + strategy.getResourceType() + " selesai diunduh.");
            } catch (Exception e) {
                System.out.println("Gagal ambil data " + strategy.getResourceType());
            }
        }
        dataStore.initializeStore(tempStore);
        System.out.println(">>> Aplikasi siap menerima request!");
    }
}