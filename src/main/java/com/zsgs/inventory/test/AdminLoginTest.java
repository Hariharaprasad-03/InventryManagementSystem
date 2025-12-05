package com.zsgs.inventory.test;

import com.zsgs.inventory.model.User;
import com.zsgs.inventory.service.UserService;

public class AdminLoginTest {
    public static void main(String[] args) {
        System.out.println("Testing Admin Login...");
        UserService userService = new UserService();
        
        // Try default credentials
        User user = userService.login("admin", "admin123");
        
        if (user != null) {
            System.out.println("Login Successful!");
            System.out.println("Username: " + user.getUsername());
            System.out.println("Is Admin: " + user.isAdmin());
            
            if (user.isAdmin()) {
                System.out.println("SUCCESS: User is correctly identified as Admin.");
            } else {
                System.out.println("FAILURE: User is NOT identified as Admin.");
            }
        } else {
            System.out.println("FAILURE: Login failed with default credentials.");
        }
    }
}
