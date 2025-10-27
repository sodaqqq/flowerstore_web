package com.example.flowerstore.payment;

public class PayPalPaymentStrategy implements Payment {

    @Override
    public String pay(double amount) {
        return "Successfully paid $" + String.format("%.2f", amount) + " using PayPal.";
    }
}