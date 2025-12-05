package com.zsgs.inventory.strategy;

public class UPIPaymentStrategy implements PaymentStrategy {
    private String upiId;

    public UPIPaymentStrategy(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid $" + amount + " using UPI: " + upiId);
        return true;
    }
}
