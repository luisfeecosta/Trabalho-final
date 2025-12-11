package com.ecommerce.product.service;

import com.ecommerce.product.exception.ProductNotFoundException;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.proxy.CurrencyProxy;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.response.CurrencyResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RefreshScope
public class ProductService {
    
    @Autowired
    private ProductRepository repository;
    
    @Autowired
    private CurrencyProxy currencyProxy;
    
    @Autowired
    private Environment environment;
    
    @Retry(name = "currency-service", fallbackMethod = "fallbackGetProductWithCurrency")
    @CircuitBreaker(name = "currency-service", fallbackMethod = "fallbackGetProductWithCurrency")
    public Product getProductWithCurrency(Long id, String currency) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Produto não encontrado com id: " + id));
        
        CurrencyResponse currencyResponse = currencyProxy.convertCurrency(
                product.getPrice().toString(),
                "USD",
                currency
        );
        
        if (currencyResponse != null) {
            product.setPrice(currencyResponse.getConvertedValue());
            product.setCurrency(currency);
        }
        
        product.setEnvironment(environment.getProperty("local.server.port"));
        
        return product;
    }
    
    public Product fallbackGetProductWithCurrency(Long id, String currency, Exception ex) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Produto não encontrado com id: " + id));
        
        product.setPrice(BigDecimal.ZERO);
        product.setCurrency("Serviço de conversão indisponível");
        product.setEnvironment("Fallback - " + environment.getProperty("local.server.port"));
        
        return product;
    }
    
    public Product createProduct(Product product) {
        return repository.save(product);
    }
}
