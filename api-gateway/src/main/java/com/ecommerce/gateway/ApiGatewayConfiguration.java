package com.ecommerce.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayConfiguration {
    
    @Bean
    public RouteLocator gatewayRouter(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(p -> p.path("/currency-service/**")
                        .uri("lb://currency-service"))
                .route(p -> p.path("/product-service/**")
                        .uri("lb://product-service"))
                .route(p -> p.path("/order-service/**")
                        .uri("lb://order-service"))
                .build();
    }
}