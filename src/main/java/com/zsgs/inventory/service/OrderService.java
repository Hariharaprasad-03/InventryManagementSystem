package com.zsgs.inventory.service;

import com.zsgs.inventory.model.Cart;
import com.zsgs.inventory.model.CartItem;
import com.zsgs.inventory.model.Order;
import com.zsgs.inventory.model.User;
import com.zsgs.inventory.model.Product;
import com.zsgs.inventory.strategy.DiscountStrategy;
import com.zsgs.inventory.strategy.NoDiscountStrategy;
import com.zsgs.inventory.exception.StockEmptyException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderService {
    private static final AtomicInteger orderIdGenerator = new AtomicInteger(1000);
    private InventoryManager inventoryManager;
    private List<Order> orderHistory;
    private DiscountStrategy discountStrategy;

    public OrderService() {
        this.inventoryManager = InventoryManager.getInstance();
        this.orderHistory = new ArrayList<>();
        this.discountStrategy = new NoDiscountStrategy(); // Default
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {

        this.discountStrategy = discountStrategy;
    }

    public Order checkout(User user) throws StockEmptyException {
        Cart cart = user.getCart();
        if (cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        // Verify stock again before finalizing
        for (CartItem item : cart.getItems()) {
            Optional<Product> productOpt = inventoryManager.getProduct(item.getProduct().getName());
            if (productOpt.isPresent()) {
                if (productOpt.get().getQuantity() < item.getQuantity()) {
                    throw new StockEmptyException("Insufficient stock for " + item.getProduct().getName() + " during checkout.");
                }
            }
        }

        // Deduct stock
        for (CartItem item : cart.getItems()) {
            inventoryManager.updateStock(item.getProduct().getName(), -item.getQuantity());
        }

        double totalAmount = cart.getTotal();
        double discountedAmount = discountStrategy.applyDiscount(totalAmount);

        Order order = new Order(
                orderIdGenerator.getAndIncrement(),
                user.getUsername(),
                new ArrayList<>(cart.getItems()), // Copy items
                discountedAmount
        );

        orderHistory.add(order);
        cart.clear();
        return order;
    }
}
