package com.example.flowerstore;

import java.util.ArrayList;
import java.util.List;

public class FlowerBucket {
    private List<FlowerPack> packs;

    public FlowerBucket() {
        this.packs = new ArrayList<>();
    }

    public void addFlowerPack(FlowerPack pack) {
        packs.add(pack);
    }
    
    public  double price() {
        int price = 0;
        
        for (FlowerPack pack : packs) {
            price += pack.getPrice();
        }
        return price;
    }

    public List<FlowerPack> getPacks() {
        return new ArrayList<>();
    }
}
