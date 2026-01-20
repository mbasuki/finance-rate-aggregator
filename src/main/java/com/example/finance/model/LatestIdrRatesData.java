package com.example.finance.model;

import java.util.Map;

public class LatestIdrRatesData {
    public String base;
    public String date;
    public Map<String, Double> rates;
    public Double usdBuySpreadIdr;

    // Bagian ini adalah Constructor yang wajib ada agar error hilang
    public LatestIdrRatesData(String base, String date, Map<String, Double> rates, Double usdBuySpreadIdr) {
        this.base = base;
        this.date = date;
        this.rates = rates;
        this.usdBuySpreadIdr = usdBuySpreadIdr;
    }
}