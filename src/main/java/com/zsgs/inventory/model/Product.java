package com.zsgs.inventory.model;

import java.util.Objects;

public abstract class Product {
    private String name;
    private double price;
    private int quantity;
    private String type;
    private java.time.LocalDate expiryDate;
    private double discount; // Percentage (0-100)

    public Product(String name, double price, int quantity, String type) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.type = type;
        this.expiryDate = java.time.LocalDate.now().plusDays(7); // Default 7 days expiry
        this.discount = 0.0;
    }

    public Product(String name, double price, int quantity, String type, java.time.LocalDate expiryDate) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.type = type;
        this.expiryDate = expiryDate;
        this.discount = 0.0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getType() {
        return type;
    }

    public java.time.LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(java.time.LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getEffectivePrice() {
        return price * (1 - discount / 100.0);
    }

    @Override
    public String toString() {
        return String.format("%-15s | %-10s | Price: $%-6.2f (Disc: %-3.0f%%) | Qty: %-4d | Exp: %s", name, type, price, discount, quantity, expiryDate);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
