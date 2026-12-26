

package com.ecommerce.orderservice.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductClient {

    private final RestTemplate restTemplate;

    public ProductClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "productService", fallbackMethod = "productFallback")
    public Object getProductById(Long productId) {

        String url = "http://product-service/api/products/" + productId;

        return restTemplate.getForObject(url, Object.class);
    }

    public Object productFallback(Long productId, Throwable ex) {
        throw new RuntimeException("Product Service is currently unavailable");
    }
}

