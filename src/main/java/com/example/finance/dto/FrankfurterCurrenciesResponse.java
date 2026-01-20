package com.example.finance.dto;

import lombok.Data;
import java.util.Map;

@Data
public class FrankfurterCurrenciesResponse {
    // The API returns a flat object like {"AUD": "Australian Dollar", ...}
    private Map<String, String> currencies; // Mapped manually or via JsonNode
}