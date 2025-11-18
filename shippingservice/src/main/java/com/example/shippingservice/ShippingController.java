package com.example.shippingservice;

import org.springframework.web.bind.annotation.*;

@RestController
public class ShippingController {

    @GetMapping("/shipping/process/{orderId}")
    public String processShipping(@PathVariable String orderId) {
        new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {

            }
            System.out.println("Shipment completed for order " + orderId);
        }).start();
        return "Shipping initiated for order " + orderId;
    }
}