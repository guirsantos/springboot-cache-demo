package org.example.cache.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExchangeRateResponse {
    private String currency;
    private BigDecimal rate;
    private LocalDateTime timestamp;
}
