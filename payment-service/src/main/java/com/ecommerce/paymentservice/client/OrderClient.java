
package com.ecommerce.paymentservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Component
public class OrderClient {

    private final RestTemplate restTemplate;

    public OrderClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "orderService", fallbackMethod = "orderFallback")
    public Object getOrderById(Long orderId) {

        String url = "http://order-service/api/orders/" + orderId;

        return restTemplate.getForObject(url, Object.class);
    }

    public Object orderFallback(Long orderId, Throwable ex) {
        throw new IllegalStateException("Order Service is currently unavailable");
    }
}
