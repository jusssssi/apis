package com.bakery.repository.specification;

import com.bakery.entity.Bread;
import com.bakery.repository.Specification;

public class BreadByNameSpecification implements Specification<Bread> {
    private final String name;

    public BreadByNameSpecification(String name) {
        this.name = name;
    }

    @Override
    public boolean isSatisfiedBy(Bread bread) {
        return bread.getName().equalsIgnoreCase(name);
    }
}