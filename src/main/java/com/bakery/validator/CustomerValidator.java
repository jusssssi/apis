package com.bakery.validator;

import com.bakery.entity.Customer;
import com.bakery.exception.ValidationException;

public class CustomerValidator {

    public static void validate(Customer customer) {
        if (customer == null) {
            throw new ValidationException("Customer cannot be null");
        }
        if (customer.getName() == null || customer.getName().trim().isEmpty()) {
            throw new ValidationException("Customer name cannot be empty");
        }
        if (customer.getEmail() != null && !customer.getEmail().contains("@")) {
            throw new ValidationException("Invalid email format");
        }
    }
}