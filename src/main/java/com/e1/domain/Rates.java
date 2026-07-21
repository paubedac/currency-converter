package com.e1.domain;

import java.util.HashMap;
import java.util.Map;
import com.e1.domain.exception.UnknownRateException;

public class Rates {
    private Map<String, Double> exchangeRates;

    public Rates() {
        exchangeRates = new HashMap<>();
        // Set base rates relative to 1 USD
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("EUR", 0.95);
        exchangeRates.put("CLP", 950.0);
        exchangeRates.put("GBP", 0.79);
    }

    public void addRate(String currencyCode, double rate) {
        this.exchangeRates.put(currencyCode.toUpperCase(), rate);
    }

    public double getRate(String currencyCode) {
        if (!this.exchangeRates.containsKey(currencyCode)) {
            throw new UnknownRateException();
        }
        return this.exchangeRates.get(currencyCode);
    }
}
