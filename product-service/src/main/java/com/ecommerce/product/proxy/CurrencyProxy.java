package com.ecommerce.product.proxy;

import com.ecommerce.product.response.CurrencyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "currency-service")
public interface CurrencyProxy {
    
    @GetMapping("/currency-service/{amount}/{from}/{to}")
    CurrencyResponse convertCurrency(
            @PathVariable("amount") String amount,
            @PathVariable("from") String from,
            @PathVariable("to") String to
    );
}