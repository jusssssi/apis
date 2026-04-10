package com.bakery.validator;

import com.bakery.entity.Order;
import com.bakery.exception.ValidationException;

public class OrderValidator {

    public static void validate(Order order) {
        if (order == null) {
            throw new ValidationException("Order cannot be null");
        }
        if (order.getCustomer() == null) {
            throw new ValidationException("Order must have a customer");
        }
        if (order.getBread() == null) {
            throw new ValidationException("Order must have a bread");
        }
        if (order.getQuantity() <= 0) {
            throw new ValidationException("Order quantity must be positive");
        }
    }
}