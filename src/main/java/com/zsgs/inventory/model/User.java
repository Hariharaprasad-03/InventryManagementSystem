package com.zsgs.inventory.model;

public class User {
    private String username;
    private String password;
    private boolean isAdmin;
    private Cart cart;

    public User(String username, String password, boolean isAdmin) {
        this.username = username;
        this.password = password;
        this.isAdmin = isAdmin;
        this.cart = new Cart();
    }

    public String getUsername() {
        return username;
    }

    public boolean validatePassword(String password) {
        return this.password.equals(password);
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public Cart getCart() {
        return cart;
    }
}
