package com.zsgs.inventory.exception;

public class StockEmptyException extends Exception {
    public StockEmptyException(String message) {
        super(message);
    }
}
