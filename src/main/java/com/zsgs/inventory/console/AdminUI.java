package com.zsgs.inventory.console;

import com.zsgs.inventory.model.Fruit;
import com.zsgs.inventory.model.Product;
import com.zsgs.inventory.model.Vegetable;
import com.zsgs.inventory.service.InventoryManager;

public class AdminUI {
    private InventoryManager inventoryManager;
    private com.zsgs.inventory.service.UserService userService;

    public AdminUI(com.zsgs.inventory.service.UserService userService) {
        this.inventoryManager = InventoryManager.getInstance();
        this.userService = userService;
    }

    public void start() {
        while (true) {
            String[] options = {
                "View Inventory", 
                "Add Fruit", 
                "Add Vegetable", 
                "Remove Expired Products",
                "Remove Product (Manual)",
                "Add Stock (Existing)",
                "Set Product Discount",
                "View Feedback",
                "Generate Admin",
                "Logout"
            };
            int choice = Menu.showMenu("Admin Menu", options);

            switch (choice) {
                case 1:
                    viewInventory();
                    break;
                case 2:
                    addProduct("Fruit");
                    break;
                case 3:
                    addProduct("Vegetable");
                    break;
                case 4:
                    removeExpired();
                    break;
                case 5:
                    removeProductManual();
                    break;
                case 6:
                    addStock();
                    break;
                case 7:
                    setDiscount();
                    break;
                case 8:
                    viewFeedback();
                    break;
                case 9:
                    generateAdmin();
                    break;
                case 10:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void viewInventory() {
        System.out.println("\n--- Current Inventory ---");
        inventoryManager.getAllProducts().forEach(System.out::println);
    }

    private void addProduct(String type) {
        try {
            String name = Menu.readString("Enter Name: ");
            double price = Menu.readDouble("Enter Price: ");
            int qty = Menu.readInt("Enter Quantity: ");

            Product product;
            if ("Fruit".equalsIgnoreCase(type)) {
                product = new Fruit(name, price, qty);
            } else {
                product = new Vegetable(name, price, qty);
            }

            inventoryManager.addProduct(product);
            System.out.println(type + " added successfully!");
        } catch (com.zsgs.inventory.exception.InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void removeExpired() {
        inventoryManager.removeExpiredProducts();
        System.out.println("Expired products removed.");
    }

    private void removeProductManual() {
        String name = Menu.readString("Enter Product Name to remove: ");
        if (inventoryManager.removeProduct(name)) {
            System.out.println("Product removed successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    private void setDiscount() {
        try {
            String name = Menu.readString("Enter Product Name: ");
            double discount = Menu.readDouble("Enter Discount Percentage (0-100): ");
            if (inventoryManager.setProductDiscount(name, discount)) {
                System.out.println("Discount applied successfully.");
            } else {
                System.out.println("Product not found.");
            }
        } catch (com.zsgs.inventory.exception.InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addStock() {
        try {
            String name = Menu.readString("Enter Product Name: ");
            int qty = Menu.readInt("Enter Quantity to Add: ");
            String dateStr = Menu.readString("Enter Expiry Date (YYYY-MM-DD): ");
            
            java.time.LocalDate expiryDate = java.time.LocalDate.parse(dateStr);
            if (inventoryManager.addStock(name, qty, expiryDate)) {
                System.out.println("Stock updated successfully.");
            } else {
                System.out.println("Product not found.");
            }
        } catch (com.zsgs.inventory.exception.InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Invalid Date Format. Please use YYYY-MM-DD.");
        }
    }

    private void viewFeedback() {
        System.out.println("\n--- User Feedback ---");
        com.zsgs.inventory.service.FeedbackService.getInstance().getAllFeedback().forEach(System.out::println);
    }

    private void generateAdmin() {
        String result = userService.generateAdmin();
        System.out.println(result);
    }
}
