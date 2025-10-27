package com.example.flowerstore;

import java.util.ArrayList;
import java.util.List;

public class Store {
    private List<Flower> inventory;

    public Store() {
        this.inventory = new ArrayList<>();
    }

    public void addFlower(Flower flower) {
        inventory.add(flower);
    }

    public List<Flower> search(FlowerType type, Color color) {
        List<Flower> results = new ArrayList<>();
        
        for (Flower flower : inventory) {
            if (flower.matches(type, color)) {
                results.add(flower);
            }
        }
        
        return results;
    }

    public List<Flower> search(FlowerType type) {
        List<Flower> results = new ArrayList<>();
        
        for (Flower flower : inventory) {
            if (flower.getFlowerType() == type) {
                results.add(flower);
            }
        }
        
        return results;
    }

    public List<Flower> search(Color color) {
        List<Flower> results = new ArrayList<>();
        
        for (Flower flower : inventory) {
            if (flower.getColor() == color) {
                results.add(flower);
            }
        }
        
        return results;
    }

    public List<Flower> getInventory() {
        return new ArrayList<>(inventory);
    }
}

