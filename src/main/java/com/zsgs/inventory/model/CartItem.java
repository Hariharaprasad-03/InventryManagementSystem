package com.zsgs.inventory.model;

public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return product.getEffectivePrice() * quantity;
    }
    
    @Override
    public String toString() {
        return String.format("%-15s | Qty: %-3d | Price/Unit: $%-6.2f | Subtotal: $%-6.2f", product.getName(), quantity, product.getEffectivePrice(), getTotalPrice());
    }
}
