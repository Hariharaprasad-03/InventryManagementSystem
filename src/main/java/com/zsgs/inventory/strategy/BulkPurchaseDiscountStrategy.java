package com.zsgs.inventory.strategy;

public class BulkPurchaseDiscountStrategy implements DiscountStrategy {
    private static final double THRESHOLD = 500.0;
    private static final double DISCOUNT_RATE = 0.10; // 10% discount

    @Override
    public double applyDiscount(double totalAmount) {
        if (totalAmount > THRESHOLD) {
            return totalAmount * (1 - DISCOUNT_RATE);
        }
        return totalAmount;
    }
}
