

package com.ecommerce.orderservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Component
public class UserClient {

    private final RestTemplate restTemplate;

    public UserClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "userService", fallbackMethod = "userFallback")
    public Object getUserById(Long userId) {

        String url = "http://user-service/api/users/" + userId;

        return restTemplate.getForObject(url, Object.class);
    }

    public Object userFallback(Long userId, Throwable ex) {
        throw new IllegalStateException("User Service is currently unavailable");
    }
}
