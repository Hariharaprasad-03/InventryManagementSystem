package com.zsgs.inventory.test;

import com.zsgs.inventory.model.Fruit;
import com.zsgs.inventory.model.User;
import com.zsgs.inventory.model.Vegetable;
import com.zsgs.inventory.service.CartService;
import com.zsgs.inventory.service.InventoryManager;
import com.zsgs.inventory.service.OrderFacade;
import com.zsgs.inventory.service.UserService;
import com.zsgs.inventory.strategy.BulkPurchaseDiscountStrategy;
import com.zsgs.inventory.strategy.CreditCardPaymentStrategy;

public class TestDriver {
    public static void main(String[] args) {
        System.out.println("=== Starting Verification Test ===\n");

        // 1. Setup Services
        InventoryManager inventory = InventoryManager.getInstance();
        UserService userService = new UserService();
        CartService cartService = new CartService();
        
        // Facade setup
        OrderFacade orderFacade = new OrderFacade();
        orderFacade.getOrderService().setDiscountStrategy(new BulkPurchaseDiscountStrategy());

        // 2. Admin Flow: Add Products & Manage
        System.out.println("--- Admin Flow ---");
        inventory.addProduct(new Fruit("Mango", 80.0, 50));
        inventory.addProduct(new Vegetable("Spinach", 20.0, 100));
        inventory.addProduct(new Fruit("BadApple", 10.0, 10)); // To be removed
        
        System.out.println("Inventory before management:");
        inventory.getAllProducts().forEach(System.out::println);

        // Remove Product
        System.out.println("\n--- Admin: Removing BadApple ---");
        inventory.removeProduct("BadApple");

        // Set Discount
        System.out.println("--- Admin: Setting 50% discount on Spinach ---");
        inventory.setProductDiscount("Spinach", 50.0);

        // Add Stock
        System.out.println("--- Admin: Adding Stock to Mango (New Expiry) ---");
        inventory.addStock("Mango", 20, java.time.LocalDate.now().plusDays(10));

        System.out.println("Inventory after management:");
        inventory.getAllProducts().forEach(System.out::println);

        // 3. User Flow: Register & Login
        System.out.println("\n--- User Flow: Registration & Login ---");
        try {
            // Check if user exists first to avoid duplicate registration error in re-runs
            // For simplicity in this driver, we'll just try-catch or assume fresh run
            try { userService.register("testuser", "pass123"); } catch (Exception e) {}
            User user = userService.login("testuser", "pass123");
            System.out.println("Logged in as: " + user.getUsername());

            // 4. User Flow: Shopping
            System.out.println("\n--- User Flow: Shopping ---");
            cartService.addToCart(user, "Mango", 5); // 5 * 80 = 400
            cartService.addToCart(user, "Spinach", 10); // 10 * (20 * 0.5) = 10 * 10 = 100
            // Total = 500. 
            
            System.out.println("Cart contents:");
            cartService.viewCart(user);

            // 5. User Flow: Checkout via Facade
            System.out.println("\n--- User Flow: Checkout (Facade) ---");
            // Simulate Payment Strategy Selection
            orderFacade.placeOrder(user, new CreditCardPaymentStrategy("1234-5678-9012-3456"));
            
            // 6. Verify Stock Update
            System.out.println("\n--- Verifying Stock Update ---");
            inventory.getAllProducts().forEach(System.out::println);

        } catch (Exception e) {
            System.out.println("Test failed with exception: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("\n=== Verification Complete ===");
    }
}
