package com.ecommerce.currency.controller;

import com.ecommerce.currency.model.Currency;
import com.ecommerce.currency.service.CurrencyConverterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.math.BigDecimal;

@RestController
@RequestMapping("/currency-service")
public class CurrencyController {
    
    @Autowired
    private CurrencyConverterService service;
    
    @GetMapping("/{amount}/{from}/{to}")
    public Currency convertCurrency(
            @PathVariable BigDecimal amount,
            @PathVariable String from,
            @PathVariable String to) {
        return service.convertCurrency(amount, from, to);
    }
    
    @PostMapping
    public Currency createCurrency(@RequestBody Currency currency) {
        return service.createCurrency(currency);
    }
}
