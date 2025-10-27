package com.example.flowerstore.delivery;

import java.util.List;

import com.example.flowerstore.Item;

public interface Delivery {
    String deliver(List<Item> items);
}