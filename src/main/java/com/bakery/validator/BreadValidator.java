package com.bakery.validator;

import com.bakery.entity.Bread;
import com.bakery.exception.ValidationException;

public class BreadValidator {

    public static void validate(Bread bread) {
        if (bread == null) {
            throw new ValidationException("Bread cannot be null");
        }
        if (bread.getName() == null || bread.getName().trim().isEmpty()) {
            throw new ValidationException("Bread name cannot be empty");
        }
        if (bread.getPrice() <= 0) {
            throw new ValidationException("Bread price must be positive");
        }
        if (bread.getWeight() <= 0) {
            throw new ValidationException("Bread weight must be positive");
        }
        if (bread.getFlourType() == null || bread.getFlourType().trim().isEmpty()) {
            throw new ValidationException("Flour type cannot be empty");
        }
    }
}