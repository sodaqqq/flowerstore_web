package com.example.flowerstore;

import com.example.flowerstore.delivery.Delivery;
import com.example.flowerstore.payment.Payment;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Item> items = new ArrayList<>();
    private Payment paymentStrategy;
    private Delivery deliveryStrategy;

    public Order() {
    }

    public void addItem(Item item) {
        this.items.add(item);
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Item item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public String processOrder() {
        if (paymentStrategy == null || deliveryStrategy == null) {
            return "Cannot process order: Payment or Delivery strategy is missing.";
        }
        
        String paymentResult = paymentStrategy.pay(calculateTotal());
        String deliveryResult = deliveryStrategy.deliver(items);
        
        return "Order processed successfully. Total: $" + calculateTotal() + 
               ". Payment Status: " + paymentResult + 
               ". Delivery Status: " + deliveryResult;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public Payment getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(Payment paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public Delivery getDeliveryStrategy() {
        return deliveryStrategy;
    }

    public void setDeliveryStrategy(Delivery deliveryStrategy) {
        this.deliveryStrategy = deliveryStrategy;
    }
}