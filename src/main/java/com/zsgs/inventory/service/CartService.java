package com.zsgs.inventory.service;

import com.zsgs.inventory.model.Cart;
import com.zsgs.inventory.model.Product;
import com.zsgs.inventory.model.User;
import com.zsgs.inventory.exception.NoItemException;
import com.zsgs.inventory.exception.StockEmptyException;
import java.util.Optional;

public class CartService {
    private InventoryManager inventoryManager;

    public CartService() {
        this.inventoryManager = InventoryManager.getInstance();
    }

    public void addToCart(User user, String productName, int quantity) throws NoItemException, StockEmptyException {
        if (user == null) throw new IllegalStateException("No user logged in");
        
        Optional<Product> productOpt = inventoryManager.getProduct(productName);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            if (product.getQuantity() >= quantity) {
                user.getCart().addItem(product, quantity);
            } else {
                throw new StockEmptyException("Insufficient stock for " + productName);
            }
        } else {
            throw new NoItemException("Product not found: " + productName);
        }
    }

    public void removeFromCart(User user, String productName) {
        if (user == null) throw new IllegalStateException("No user logged in");
        user.getCart().removeItem(productName);
    }

    public void viewCart(User user) {
        if (user == null) {
            System.out.println("Please login first.");
            return;
        }
        Cart cart = user.getCart();
        if (cart.getItems().isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            System.out.println("--- Your Cart ---");
            cart.getItems().forEach(System.out::println);
            System.out.printf("Total: $%.2f%n", cart.getTotal());
        }
    }
}
