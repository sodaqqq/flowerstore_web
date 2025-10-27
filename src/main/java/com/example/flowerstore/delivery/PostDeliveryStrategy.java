package com.example.flowerstore.delivery;

import java.util.List;

import com.example.flowerstore.Item;

public class PostDeliveryStrategy implements Delivery {

    @Override
    public String deliver(List<Item> items) {
        int totalItems = items.stream().mapToInt(Item::getQuantity).sum();
        return "Order with " + totalItems + " items prepared for Post Delivery.";
    }
}