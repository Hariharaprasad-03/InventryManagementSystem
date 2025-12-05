package com.zsgs.inventory.strategy;

public class CODPaymentStrategy implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("Will pay $" + amount + " via Cash on Delivery.");
        return true;
    }
}
