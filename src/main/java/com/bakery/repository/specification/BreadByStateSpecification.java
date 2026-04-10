package com.bakery.repository.specification;

import com.bakery.entity.Bread;
import com.bakery.state.ProductState;
import com.bakery.repository.Specification;

public class BreadByStateSpecification implements Specification<Bread> {
    private final ProductState state;

    public BreadByStateSpecification(ProductState state) {
        this.state = state;
    }

    @Override
    public boolean isSatisfiedBy(Bread bread) {
        return bread.getState() == state;
    }
}