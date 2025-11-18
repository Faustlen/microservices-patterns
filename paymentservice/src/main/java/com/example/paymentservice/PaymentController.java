package com.example.paymentservice;

import org.springframework.web.bind.annotation.*;

@RestController
public class PaymentController {

    @GetMapping("/payment/process/{orderId}")
    public String processPayment(@PathVariable String orderId) {
        if (Math.random() < 0.5) {
            throw new RuntimeException("Simulated payment failure");
        }
        return "Order " + orderId + " has been paid";
    }
}