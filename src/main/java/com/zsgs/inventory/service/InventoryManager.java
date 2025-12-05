package com.zsgs.inventory.service;

import com.zsgs.inventory.model.Product;
import com.zsgs.inventory.model.Fruit;
import com.zsgs.inventory.model.Vegetable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InventoryManager {
    private static InventoryManager instance;
    private List<Product> products;

    private InventoryManager() {
        products = new ArrayList<>();
        // Initial seed data
        products.add(new Fruit("Apple", 100.0, 50));
        products.add(new Fruit("Banana", 40.0, 100));
        products.add(new Vegetable("Carrot", 50.0, 80));
        products.add(new Vegetable("Potato", 30.0, 120));
    }

    public static synchronized InventoryManager getInstance() {
        if (instance == null) {
            instance = new InventoryManager();
        }
        return instance;
    }

    public void addProduct(Product product) {
        Optional<Product> existing = products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(product.getName()))
                .findFirst();
        
        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + product.getQuantity());
        } else {
            products.add(product);
        }
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Optional<Product> getProduct(String name) {
        return products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public boolean updateStock(String productName, int quantityChange) {
        Optional<Product> productOpt = getProduct(productName);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            int newQuantity = product.getQuantity() + quantityChange;
            if (newQuantity >= 0) {
                product.setQuantity(newQuantity);
                return true;
            }
        }
        return false;
    }

    public void removeExpiredProducts() {
        java.time.LocalDate today = java.time.LocalDate.now();
        products.removeIf(p -> p.getExpiryDate().isBefore(today));
    }

    public boolean removeProduct(String productName) {
        return products.removeIf(p -> p.getName().equalsIgnoreCase(productName));
    }

    public boolean setProductDiscount(String productName, double discount) {
        Optional<Product> productOpt = getProduct(productName);
        if (productOpt.isPresent()) {
            productOpt.get().setDiscount(discount);
            return true;
        }
        return false;
    }

    public boolean addStock(String productName, int quantity, java.time.LocalDate expiryDate) {
        Optional<Product> productOpt = getProduct(productName);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            product.setQuantity(product.getQuantity() + quantity);
            if (expiryDate != null) {
                product.setExpiryDate(expiryDate);
            }
            return true;
        }
        return false;
    }
}
