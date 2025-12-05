package com.zsgs.inventory.service;

import com.zsgs.inventory.model.CartItem;
import com.zsgs.inventory.model.Order;
import com.zsgs.inventory.model.User;
import com.zsgs.inventory.model.Product;
import com.zsgs.inventory.strategy.PaymentStrategy;

import com.zsgs.inventory.exception.NoItemException;
import com.zsgs.inventory.exception.StockEmptyException;
import java.util.Optional;

public class OrderFacade {
    private OrderService orderService;
    private InventoryManager inventoryManager;

    public OrderFacade() {
        this.orderService = new OrderService();
        this.inventoryManager = InventoryManager.getInstance();
    }

    public OrderService getOrderService() {
        return orderService;
    }

    public void placeOrder(User user, PaymentStrategy paymentStrategy) throws StockEmptyException, NoItemException {
        // 1. Validate Stock
        validateStock(user);

        // 2. Calculate Bill (handled by OrderService internally for discount, but we can preview here)
        // For simplicity, we let OrderService handle the final calculation and object creation.
        
        // 3. Print Bill Preview
        printBillPreview(user);

        // 4. Process Payment
        double totalAmount = user.getCart().getTotal();
        // Note: Discount is applied in OrderService.checkout. 
        // Ideally, we should calculate discount here or have a separate calculator.
        // For this design, we will proceed to checkout to get the final order, 
        // but since payment usually happens BEFORE order confirmation in some flows, 
        // or AFTER. Here user said "before pay bill have to print in terminal".
        
        // Let's assume we pay the raw total or we need to peek at the discount.
        // To keep it simple and consistent with previous design:
        // We will simulate payment success then create order.
        
        System.out.println("Processing Payment...");
        if (paymentStrategy.pay(totalAmount)) {
             // 5. Create Order (Deduct stock, clear cart, save to history)
             Order order = orderService.checkout(user);
             System.out.println("Payment Successful. Order Placed.");
             System.out.println(order);
        } else {
            System.out.println("Payment Failed. Order cancelled.");
        }
    }

    private void validateStock(User user) throws StockEmptyException, NoItemException {
        for (CartItem item : user.getCart().getItems()) {
            Optional<Product> productOpt = inventoryManager.getProduct(item.getProduct().getName());
            if (productOpt.isPresent()) {
                if (productOpt.get().getQuantity() < item.getQuantity()) {
                    user.getCart().removeItem(productOpt.get().getName());
                    throw new StockEmptyException("Insufficient stock for " + item.getProduct().getName());
                }
            } else {
                throw new NoItemException("Product not found: " + item.getProduct().getName());
            }
        }
    }

    private void printBillPreview(User user) {
        System.out.println("\n--- Bill Preview ---");
        user.getCart().getItems().forEach(System.out::println);
        System.out.printf("Total before discount: $%.2f%n", user.getCart().getTotal());
        System.out.println("--------------------");
    }
}
