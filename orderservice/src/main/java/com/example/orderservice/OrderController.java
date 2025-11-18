package com.example.orderservice;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
public class OrderController {

    private RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/orders")
    public String createOrder(@RequestParam String orderId) {
        String paymentResult = callPayment(orderId);
        try {
            restTemplate.getForObject(
                    "http://shipping-service:8083/shipping/process/" + orderId, String.class);
        } catch (Exception e) {
        }
        return "Order " + orderId + " processed. " + paymentResult;
    }

    @Retry(name = "paymentService", fallbackMethod = "paymentFallback")
    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public String callPayment(String orderId) {
        return restTemplate.getForObject(
                "http://payment-service:8082/payment/process/" + orderId, String.class);
    }

    public String paymentFallback(String orderId, Throwable t) {
        return "Payment failed for order " + orderId;
    }
}