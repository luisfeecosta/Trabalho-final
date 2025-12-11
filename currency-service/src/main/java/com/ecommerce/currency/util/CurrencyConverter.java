package com.ecommerce.currency.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CurrencyConverter {
    
    public static BigDecimal convertValue(BigDecimal amount, BigDecimal conversionFactor) {
        return amount.multiply(conversionFactor).setScale(2, RoundingMode.HALF_UP);
    }
}