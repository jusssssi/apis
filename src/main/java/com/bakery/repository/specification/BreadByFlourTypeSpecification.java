package com.bakery.repository.specification;

import com.bakery.entity.Bread;
import com.bakery.repository.Specification;

public class BreadByFlourTypeSpecification implements Specification<Bread> {
    private final String flourType;

    public BreadByFlourTypeSpecification(String flourType) {
        this.flourType = flourType;
    }

    @Override
    public boolean isSatisfiedBy(Bread bread) {
        return bread.getFlourType().equals(flourType);
    }
}