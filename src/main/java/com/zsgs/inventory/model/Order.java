package com.zsgs.inventory.model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private int orderId;
    private String username;
    private List<CartItem> items;
    private double totalAmount;
    private LocalDateTime orderDate;

    public Order(int orderId, String username, List<CartItem> items, double totalAmount) {
        this.orderId = orderId;
        this.username = username;
        this.items = items;
        this.totalAmount = totalAmount;
        this.orderDate = LocalDateTime.now();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID: ").append(orderId).append("\n");
        sb.append("User: ").append(username).append("\n");
        sb.append("Date: ").append(orderDate).append("\n");
        sb.append("Items:\n");
        for (CartItem item : items) {
            sb.append("  - ").append(item).append("\n");
        }
        sb.append("Total Amount: $").append(String.format("%.2f", totalAmount)).append("\n");
        return sb.toString();
    }
}
