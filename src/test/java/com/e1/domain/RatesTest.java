package com.e1.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.e1.domain.exception.UnknownRateException;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Rates (Rates)")
public class RatesTest {
    @Test
    @DisplayName("Should throw UnknownRateException when rate does not exist")
    void shouldThrowUnknownRateExceptionWhenRateDoesNotExist() {
        // Arrange
        String requestedRate = "ARS";
        Rates rates = new Rates();

        // Act & Assert
        assertThatThrownBy(() -> rates.getRate(requestedRate)).isInstanceOf(UnknownRateException.class);
    }

    @DisplayName("Should get existing rate")
    void shouldGetRate() {
        // Arrange
        String requestedRate = "CLP";
        Rates rates = new Rates();

        // Act & Assert
        assertThatCode(() -> rates.getRate(requestedRate)).doesNotThrowAnyException();
        assertEquals(950.0, rates.getRate(requestedRate));
    }


    @DisplayName("Should get an added rate does not exist")
    void shouldGetAnAddedRate() {
        // Arrange
        String newRateCurrencyCode = "ARS";
        double newConvertionRate = 1477.74;
        Rates rates = new Rates();

        // Act & Assert
        rates.addRate(newRateCurrencyCode, newConvertionRate);
        assertThatCode(() -> rates.getRate(newRateCurrencyCode)).doesNotThrowAnyException();
        assertEquals(newConvertionRate, rates.getRate(newRateCurrencyCode));
    }


    @DisplayName("Should get rate added with lowercase")
    void shouldAddRateWithLowercase() {
        // Arrange
        String currencyCode = "ars";
        double rate = 1477.74;
        Rates rates = new Rates();

        // Act
        rates.addRate(currencyCode, rate);

        // Assert
        assertEquals(rate, rates.getRate("ARS")); // Replace with your getter method
    }
}
