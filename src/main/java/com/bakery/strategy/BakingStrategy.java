package com.bakery.strategy;

import com.bakery.entity.Bread;
import com.bakery.state.ProductState;

public interface BakingStrategy {
    void bake(Bread bread);
    int getBakingTime();
    int getTemperature();
}