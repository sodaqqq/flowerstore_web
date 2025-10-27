package com.example.flowerstore.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.flowerstore.Color;
import com.example.flowerstore.Flower;
import com.example.flowerstore.FlowerType;
import com.example.flowerstore.Item;
import com.example.flowerstore.Order;
import com.example.flowerstore.delivery.DHLDeliveryStrategy;
import com.example.flowerstore.delivery.Delivery;
import com.example.flowerstore.delivery.PostDeliveryStrategy;
import com.example.flowerstore.payment.CreditCardPaymentStrategy;
import com.example.flowerstore.payment.PayPalPaymentStrategy;
import com.example.flowerstore.payment.Payment;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    
    private final Map<String, Delivery> deliveryStrategies = new HashMap<>();
    private final Map<String, Payment> paymentStrategies = new HashMap<>();

    public OrderController() {
        deliveryStrategies.put("post", new PostDeliveryStrategy());
        deliveryStrategies.put("dhl", new DHLDeliveryStrategy());
        
        paymentStrategies.put("creditcard", new CreditCardPaymentStrategy());
        paymentStrategies.put("paypal", new PayPalPaymentStrategy());
    }

    private Order createTestOrder() {
        Order order = new Order();
        
        Flower rose = new Flower(FlowerType.ROSE, Color.RED, 5.5, 10.99);
        Flower tulip = new Flower(FlowerType.TULIP, Color.PINK, 4.8, 7.99);

        order.addItem(new Item(rose, 5));
        order.addItem(new Item(tulip, 3));

        return order;
    }


    @PostMapping("/process")
    public ResponseEntity<String> processOrder(
            @RequestParam String paymentStrategyName,
            @RequestParam String deliveryStrategyName) {

        Payment paymentStrategy = paymentStrategies.get(paymentStrategyName.toLowerCase());
        Delivery deliveryStrategy = deliveryStrategies.get(deliveryStrategyName.toLowerCase());

        if (paymentStrategy == null) {
            return ResponseEntity.badRequest().body("Unknown payment strategy: " + paymentStrategyName);
        }
        if (deliveryStrategy == null) {
            return ResponseEntity.badRequest().body("Unknown delivery strategy: " + deliveryStrategyName);
        }

        Order order = createTestOrder();
        order.setPaymentStrategy(paymentStrategy);
        order.setDeliveryStrategy(deliveryStrategy);
        
        String result = order.processOrder();
        
        return ResponseEntity.ok(result);
    }
    

    @GetMapping("/strategies")
    public ResponseEntity<Map<String, List<String>>> getAvailableStrategies() {
        Map<String, List<String>> strategies = new HashMap<>();
        strategies.put("payment", List.copyOf(paymentStrategies.keySet()));
        strategies.put("delivery", List.copyOf(deliveryStrategies.keySet()));
        
        return ResponseEntity.ok(strategies);
    }
}