package com.example.flowerstore;

public class Flower {
    private double sepalLength;
    private Color color;
    private double price;
    private FlowerType flowerType;

    public Flower() {
    }

    public Flower(FlowerType flowerType, Color color, double sepalLength, double price) {
        this.flowerType = flowerType;
        this.color = color;
        this.sepalLength = sepalLength;
        this.price = price;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public Color getColor() {
        return color;
    }

    public double getPrice() {
        return price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }

    public void setSepalLength(double sepalLength) {
        this.sepalLength = sepalLength;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean matches(FlowerType type, Color color) {
        return this.flowerType == type && this.color == color;
    }

}