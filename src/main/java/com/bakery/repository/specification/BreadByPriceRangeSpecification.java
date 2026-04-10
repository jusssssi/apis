package com.bakery.repository.specification;

import com.bakery.entity.Bread;
import com.bakery.repository.Specification;

public class BreadByPriceRangeSpecification implements Specification<Bread> {
    private final double minPrice;
    private final double maxPrice;

    public BreadByPriceRangeSpecification(double minPrice, double maxPrice) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    @Override
    public boolean isSatisfiedBy(Bread bread) {
        return bread.getPrice() >= minPrice && bread.getPrice() <= maxPrice;
    }
}