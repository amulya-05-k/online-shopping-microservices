
package com.ecommerce.paymentservice.service;

import com.ecommerce.paymentservice.client.OrderClient;
import com.ecommerce.paymentservice.entity.Payment;
import com.ecommerce.paymentservice.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

import java.util.List;
import java.util.Map;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderClient orderClient;

    public PaymentService(PaymentRepository paymentRepository,
                          OrderClient orderClient) {
        this.paymentRepository = paymentRepository;
        this.orderClient = orderClient;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    public Payment savePayment(Payment payment) {

        if (payment.getOrderId() == null) {
            throw new IllegalArgumentException("Order ID is required");
        }

        Object order;

        try {
            order = orderClient.getOrderById(payment.getOrderId());
        } catch (RestClientException e) {
            throw new IllegalStateException("Order Service is unavailable");
        }

        if (order == null) {
            throw new IllegalArgumentException("Order does not exist");
        }

        double orderTotal = ((Number) ((Map<?, ?>) order)
                .get("totalPrice")).doubleValue();

        if (payment.getAmount() != orderTotal) {
            throw new IllegalArgumentException(
                    "Payment amount does not match order total");
        }

        payment.setStatus("SUCCESS");

        return paymentRepository.save(payment);
    }

    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }

    public Payment updatePayment(Long id, Payment newPayment) {

        Payment payment = paymentRepository.findById(id).orElse(null);

        if (payment != null) {
            payment.setOrderId(newPayment.getOrderId());
            payment.setAmount(newPayment.getAmount());
            payment.setPaymentMethod(newPayment.getPaymentMethod());
            payment.setStatus(newPayment.getStatus());

            return paymentRepository.save(payment);
        }

        return null;
    }
}
