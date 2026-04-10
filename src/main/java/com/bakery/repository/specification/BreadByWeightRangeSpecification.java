package com.bakery.repository.specification;

import com.bakery.entity.Bread;
import com.bakery.repository.Specification;

public class BreadByWeightRangeSpecification implements Specification<Bread> {
    private final double minWeight;
    private final double maxWeight;

    public BreadByWeightRangeSpecification(double minWeight, double maxWeight) {
        this.minWeight = minWeight;
        this.maxWeight = maxWeight;
    }

    @Override
    public boolean isSatisfiedBy(Bread bread) {
        return bread.getWeight() >= minWeight && bread.getWeight() <= maxWeight;
    }
}