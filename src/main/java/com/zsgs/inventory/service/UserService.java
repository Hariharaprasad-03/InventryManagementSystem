package com.zsgs.inventory.service;

import com.zsgs.inventory.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService {
    private List<User> users;
    private User currentUser;

    public UserService() {
        users = new ArrayList<>();
        // Default admin
        users.add(new User("admin", "admin123", true));
        // Default user
        users.add(new User("user", "user123", false));
    }

    public User register(String username, String password) {
        if (users.stream().anyMatch(u -> u.getUsername().equalsIgnoreCase(username))) {
            throw new IllegalArgumentException("Username already exists");
        }
        User newUser = new User(username, password, false);
        users.add(newUser);
        return newUser;
    }

    public User login(String username, String password) {
        Optional<User> userOpt = users.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username) && u.validatePassword(password))
                .findFirst();
        
        if (userOpt.isPresent()) {
            currentUser = userOpt.get();
            return currentUser;
        }
        return null;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public String generateAdmin() {
        String adminUser = "admin" + (users.size() + 1);
        String adminPass = "pass" + (int)(Math.random() * 10000);
        users.add(new User(adminUser, adminPass, true));
        return "Created Admin - User: " + adminUser + ", Pass: " + adminPass;
    }
}
