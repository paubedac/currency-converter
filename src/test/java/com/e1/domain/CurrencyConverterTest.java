package com.e1.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;

@DisplayName("Currency Converter (CurrencyConverter)")
public class CurrencyConverterTest {
    @Test
    public void shouldConvertUSDintoEUR() {
        // Arrange
        CurrencyConverter currencyConverter = new CurrencyConverter();
        Rates rates = new Rates();

        // Act
        double usdAmount = 45;
        double expectedEurAmount = 42.75;
        double usdToEurRate = rates.getRate("EUR");
        double convertedAmount = currencyConverter.convertedAmount(usdAmount, usdToEurRate);

        // Assert
        assertEquals(expectedEurAmount,convertedAmount);
    }
}
