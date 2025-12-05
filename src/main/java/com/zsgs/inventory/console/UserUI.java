package com.zsgs.inventory.console;

import com.zsgs.inventory.model.Order;
import com.zsgs.inventory.model.User;
import com.zsgs.inventory.service.CartService;
import com.zsgs.inventory.service.InventoryManager;
import com.zsgs.inventory.service.OrderFacade;
import com.zsgs.inventory.service.OrderService;
import com.zsgs.inventory.strategy.BulkPurchaseDiscountStrategy;
import com.zsgs.inventory.strategy.CODPaymentStrategy;
import com.zsgs.inventory.strategy.CreditCardPaymentStrategy;
import com.zsgs.inventory.strategy.PaymentStrategy;
import com.zsgs.inventory.strategy.UPIPaymentStrategy;
import com.zsgs.inventory.exception.NoItemException;
import com.zsgs.inventory.exception.StockEmptyException;

public class UserUI {
    private User user;
    private InventoryManager inventoryManager;
    private CartService cartService;
    private OrderService orderService;

    public UserUI(User user) {
        this.user = user;
        this.inventoryManager = InventoryManager.getInstance();
        this.cartService = new CartService();
        this.orderService = new OrderService();
        // Apply bulk discount strategy for demonstration
        this.orderService.setDiscountStrategy(new BulkPurchaseDiscountStrategy());
    }

    public void start() {
        while (true) {
            String[] options = {"View Products", "Add to Cart", "View Cart", "Checkout", "Submit Feedback", "Logout"};
            int choice = Menu.showMenu("User Menu (" + user.getUsername() + ")", options);

            switch (choice) {
                case 1:
                    viewProducts();
                    break;
                case 2:
                    addToCart();
                    break;
                case 3:
                    cartService.viewCart(user);
                    break;
                case 4:
                    checkout();
                    break;
                case 5:
                    submitFeedback();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void submitFeedback() {
        String msg = Menu.readString("Enter your feedback: ");
        com.zsgs.inventory.service.FeedbackService.getInstance().addFeedback(user.getUsername(), msg);
        System.out.println("Feedback submitted! Thank you.");
    }

    private void viewProducts() {
        System.out.println("\n--- Available Products ---");
        inventoryManager.getAllProducts().forEach(System.out::println);
    }

    private void addToCart() {
        viewProducts();
        String name = Menu.readString("Enter Product Name to add: ");
        try {
            int qty = Menu.readInt("Enter Quantity: ");
            cartService.addToCart(user, name, qty);
            System.out.println("Added to cart!");
        } catch (com.zsgs.inventory.exception.InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException | NoItemException | StockEmptyException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void checkout() {
        if (user.getCart().getItems().isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        // Select Payment Method
        String[] paymentOptions = {"Credit Card", "UPI", "Cash on Delivery"};
        int choice = Menu.showMenu("Select Payment Method", paymentOptions);
        
        PaymentStrategy strategy = null;
        try {
            switch (choice) {
                case 1:
                    String card = Menu.readString("Enter Card Number: ");
                    strategy = new CreditCardPaymentStrategy(card);
                    break;
                case 2:
                    String upi = Menu.readString("Enter UPI ID: ");
                    strategy = new UPIPaymentStrategy(upi);
                    break;
                case 3:
                    strategy = new CODPaymentStrategy();
                    break;
                default:
                    System.out.println("Invalid payment selection.");
                    return;
            }
        } catch (Exception e) { // Catch any unexpected errors during strategy creation
             System.out.println("Error creating payment strategy: " + e.getMessage());
             return;
        }

        try {
            OrderFacade facade = new OrderFacade();
            // Apply the same discount strategy as before if needed, or configure facade
            facade.getOrderService().setDiscountStrategy(new BulkPurchaseDiscountStrategy());
            
            facade.placeOrder(user, strategy);
        } catch (IllegalStateException | StockEmptyException | NoItemException e) {
            System.out.println("Checkout Failed: " + e.getMessage());
        }
    }
}
