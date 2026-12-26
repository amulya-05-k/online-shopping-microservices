
package com.ecommerce.orderservice.service;

import com.ecommerce.orderservice.entity.Order;
import com.ecommerce.orderservice.repository.OrderRepository;
import com.ecommerce.orderservice.client.ProductClient;
import com.ecommerce.orderservice.client.UserClient;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final UserClient userClient;

    public OrderService(OrderRepository orderRepository,
                        ProductClient productClient,
                        UserClient userClient) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
        this.userClient = userClient;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }
    private double calculateTotalPrice(Order order) {

        if (order.getUserId() == null ||
            order.getProductId() == null ||
            order.getQuantity() <= 0) {
            throw new IllegalArgumentException(
                "Valid user ID, product ID and quantity are required"
            );
        }

        try {
            userClient.getUserById(order.getUserId());
        } catch (HttpClientErrorException.NotFound e) {
            throw new IllegalArgumentException("User does not exist");
        } catch (RestClientException e) {
            throw new IllegalStateException("User Service is unavailable");
        }

        Object product;

        try {
            product = productClient.getProductById(order.getProductId());
        } catch (HttpClientErrorException.NotFound e) {
            throw new IllegalArgumentException("Product does not exist");
        } catch (RestClientException e) {
            throw new IllegalStateException("Product Service is unavailable");
        }

        if (!(product instanceof Map<?, ?>)) {
            throw new IllegalStateException("Product Service returned invalid data");
        }

        Map<?, ?> details = (Map<?, ?>) product;

        Number price = (Number) details.get("price");
        Number stock = (Number) details.get("quantity");

        if (price == null || stock == null) {
            throw new IllegalStateException("Product details are incomplete");
        }

        if (stock.intValue() < order.getQuantity()) {
            throw new IllegalArgumentException("Insufficient product stock");
        }

        return price.doubleValue() * order.getQuantity();
    }


    public Order saveOrder(Order order) {

        double totalPrice = calculateTotalPrice(order);

        order.setTotalPrice(totalPrice);
        order.setStatus("PENDING");

        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    public Order updateOrder(Long id, Order newOrder) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Order does not exist"
                ));

        double totalPrice = calculateTotalPrice(newOrder);

        order.setUserId(newOrder.getUserId());
        order.setProductId(newOrder.getProductId());
        order.setQuantity(newOrder.getQuantity());
        order.setTotalPrice(totalPrice);
        order.setStatus(newOrder.getStatus());

        return orderRepository.save(order);
    }
    public Order updateOrderStatus(Long id, String status) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Order does not exist"
                ));

        order.setStatus(status);

        return orderRepository.save(order);
    }
}
