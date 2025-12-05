package com.zsgs.inventory.console;

import com.zsgs.inventory.model.User;
import com.zsgs.inventory.service.UserService;

public class Main {
    private static UserService userService = new UserService();

    public static void main(String[] args) {
        System.out.println("Welcome to Vegetable and Fruit E-Commerce System");

        while (true) {
            String[] options = {"Login", "Register", "Exit"};
            int choice = Menu.showMenu("Main Menu", options);

            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    register();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void login() {
        String username = Menu.readString("Username: ");
        String password = Menu.readString("Password: ");

        User user = userService.login(username, password);
        if (user != null) {
            startUserSession(user);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private static void register() {
        String username = Menu.readString("Enter new Username: ");
        String password = Menu.readString("Enter new Password: ");
        try {
            userService.register(username, password);
            System.out.println("Registration successful! Logging you in...");
            
            // Auto-login
            User user = userService.login(username, password);
            if (user != null) {
                startUserSession(user);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    private static void startUserSession(User user) {
        System.out.println("Login successful! Welcome " + user.getUsername());
        if (user.isAdmin()) {
            new AdminUI(userService).start();
        } else {
            new UserUI(user).start();
        }
        userService.logout();
    }
}
