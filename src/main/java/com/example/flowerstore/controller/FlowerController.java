package com.example.flowerstore.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.flowerstore.Color;
import com.example.flowerstore.Flower;
import com.example.flowerstore.FlowerType;

@RestController
@RequestMapping("/api/v1/flowers")
public class FlowerController {

    @GetMapping
    public List<Flower> getAllFlowers() {

        return List.of(
            new Flower(FlowerType.ROSE, Color.RED, 5.5, 10.99),
            new Flower(FlowerType.ROSE, Color.PINK, 5.2, 9.99),
            new Flower(FlowerType.TULIP, Color.PINK, 4.8, 7.99),
            new Flower(FlowerType.CHAMOMILE, Color.BLUE, 3.2, 5.99),
            new Flower(FlowerType.TULIP, Color.RED, 4.5, 8.49)
        );
    }
}