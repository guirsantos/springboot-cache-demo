package org.example.cache.service;

import org.example.cache.dto.ExchangeRateResponse;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class ExchangeRateService {

    @Cacheable(value = "exchangeRates", key = "#currency")
    public ExchangeRateResponse getExchangeRate(String currency) {
        simulateSlowExternalApi();

        return ExchangeRateResponse.builder()
                .currency(currency)
                .rate(BigDecimal.valueOf(5.20))
                .timestamp(LocalDateTime.now())
                .build();
    }

    private void simulateSlowExternalApi() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}