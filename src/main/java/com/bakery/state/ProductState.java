package com.bakery.state;

public enum ProductState {
    PREPARING("Preparing"),
    BAKING("Baking"),
    READY("Ready"),
    SOLD("Sold"),
    EXPIRED("Expired");

    private final String description;

    ProductState(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}