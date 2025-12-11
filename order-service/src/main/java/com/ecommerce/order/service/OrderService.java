package com.ecommerce.order.service;

import com.ecommerce.order.exception.OrderNotFoundException;
import com.ecommerce.order.model.Order;
import com.ecommerce.order.repository.OrderRepository;
import com.ecommerce.order.response.ProductResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository repository;
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private Environment environment;
    
    public Order getOrderWithConvertedPrice(Long id, String currency) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Pedido não encontrado com id: " + id));
        
        order.getItems().forEach(item -> {
            Map<String, String> params = new HashMap<>();
            params.put("id", item.getProductId().toString());
            params.put("currency", currency);
            
            ProductResponse product = restTemplate.getForObject(
                    "http://localhost:8100/product-service/{id}/{currency}",
                    ProductResponse.class,
                    params
            );
            
            if (product != null) {
                item.setUnitPrice(product.getPrice());
                item.setSubtotal(product.getPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity())));
            }
        });
        
        order.setEnvironment(environment.getProperty("local.server.port"));
        
        return order;
    }
}
