package com.example.finance.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class FrankfurterLatestResponse {
    
    // PASTIKAN ADA KATA 'public' DI DEPANNYA
    public String amount;
    public String base;
    public String date;
    
    @JsonProperty("rates")
    public Map<String, Double> rates;
}