package com.example.flowerstore.delivery;

import java.util.List;

import com.example.flowerstore.Item;

public class DHLDeliveryStrategy implements Delivery {

    @Override
    public String deliver(List<Item> items) {
        int totalPacks = items.size();
        return "Order placed with DHL for express delivery. Number of packs: " + totalPacks + ".";
    }
}