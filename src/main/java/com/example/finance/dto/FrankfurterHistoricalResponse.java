package com.example.finance.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
public class FrankfurterHistoricalResponse {
    @JsonProperty("start_date")
    private String startDate;
    @JsonProperty("end_date")
    private String endDate;
    private String base;
    @JsonProperty("rates")
    private Map<String, Map<String, Double>> rates; // Date -> Currency -> Rate
}