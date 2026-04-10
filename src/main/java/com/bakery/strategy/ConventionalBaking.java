package com.bakery.strategy;

import com.bakery.entity.Bread;
import com.bakery.state.ProductState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ConventionalBaking implements BakingStrategy {
    private static final Logger logger = LogManager.getLogger(ConventionalBaking.class);

    @Override
    public void bake(Bread bread) {
        logger.info("Baking {} using conventional method at 180°C for 35 minutes", bread.getName());
        bread.setState(ProductState.BAKING);
        try {
            Thread.sleep(100); // Симуляция выпекания
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        bread.setState(ProductState.READY);
        logger.info("{} is ready!", bread.getName());
    }

    @Override
    public int getBakingTime() {
        return 35;
    }

    @Override
    public int getTemperature() {
        return 180;
    }
}