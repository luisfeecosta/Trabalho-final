package com.ecommerce.product.controller;

import com.ecommerce.product.model.Product;
import com.ecommerce.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product-service")
public class ProductController {
    
    @Autowired
    private ProductService service;
    
    @GetMapping("/{id}/{currency}")
    public Product getProduct(
            @PathVariable Long id,
            @PathVariable String currency) {
        return service.getProductWithCurrency(id, currency);
    }
    
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return service.createProduct(product);
    }
}
