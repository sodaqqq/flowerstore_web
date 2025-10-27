package com.example.flowerstore;

import java.util.List;

public class Demo {
    public static void main(String[] args) {

        Store store = new Store();

        store.addFlower(new Rose(Color.RED, 5.5, 10.99));
        store.addFlower(new Rose(Color.PINK, 5.2, 9.99));
        store.addFlower(new Tulip(Color.PINK, 4.8, 7.99));
        store.addFlower(new Chamomile(Color.BLUE, 3.2, 5.99));
        store.addFlower(new Tulip(Color.RED, 4.5, 8.49));
        
        // search for pink tulips
        System.out.println("Searching for Pink Tulips:");
        List<Flower> pinkTulips = store.search(FlowerType.TULIP, Color.PINK);
        for (Flower flower : pinkTulips) {
            System.out.println("found: " + flower.getFlowerType() + 
                             " - color: " + flower.getColor() + 
                             " - price: $" + flower.getPrice());
        
                             FlowerBucket bucket = new FlowerBucket();

        bucket.addFlowerPack(new FlowerPack(new Rose(Color.RED, 5.5, 10.99), 5));
        bucket.addFlowerPack(new FlowerPack(new Tulip(Color.PINK, 4.8, 7.99), 3));
    }
}
}
  
