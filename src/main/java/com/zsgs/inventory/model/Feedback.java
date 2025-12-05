package com.zsgs.inventory.model;

import java.time.LocalDateTime;

public class Feedback {
    private String username;
    private String message;
    private LocalDateTime timestamp;

    public Feedback(String username, String message) {
        this.username = username;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getUsername() {
        return username;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %s", timestamp, username, message);
    }
}
