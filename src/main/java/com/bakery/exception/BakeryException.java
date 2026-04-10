package com.bakery.exception;

public class BakeryException extends RuntimeException {
    public BakeryException(String message) {
        super(message);
    }

    public BakeryException(String message, Throwable cause) {
        super(message, cause);
    }
}