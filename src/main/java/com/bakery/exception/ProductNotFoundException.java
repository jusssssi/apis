package com.bakery.exception;

public class ProductNotFoundException extends BakeryException {
    public ProductNotFoundException(String message) {
        super(message);
    }
}