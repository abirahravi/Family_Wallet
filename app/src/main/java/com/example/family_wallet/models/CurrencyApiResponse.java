package com.example.family_wallet.models;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

public class CurrencyApiResponse {
    @SerializedName("base")
    private String baseCurrency;

    @SerializedName("rates")
    private Map<String, Double> rates; // விசை: "LKR", மதிப்பு: 320.50

    @SerializedName("timestamp")
    private long timestamp;

    // Getters and Setters
    public String getBaseCurrency() { return baseCurrency; }
    public Map<String, Double> getRates() { return rates; }
    public long getTimestamp() { return timestamp; }
}