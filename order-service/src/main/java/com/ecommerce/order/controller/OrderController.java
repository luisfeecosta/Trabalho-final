package com.ecommerce.order.controller;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order-service")
public class OrderController {
    
    @Autowired
    private OrderService service;
    
    @GetMapping("/{id}/{currency}")
    public Order getOrder(
            @PathVariable Long id,
            @PathVariable String currency) {
        return service.getOrderWithConvertedPrice(id, currency);
    }
}
