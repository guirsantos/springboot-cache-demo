package org.example.cache.controller;

import org.example.cache.dto.ExchangeRateResponse;
import org.example.cache.service.ExchangeRateService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/exchange-rates")
public class ExchangeRateController {

    private final ExchangeRateService service;

    public ExchangeRateController(ExchangeRateService service) {
        this.service = service;
    }

    @GetMapping("/{currency}")
    public ExchangeRateResponse getExchangeRate(@PathVariable String currency) {
        return service.getExchangeRate(currency);
    }
}
