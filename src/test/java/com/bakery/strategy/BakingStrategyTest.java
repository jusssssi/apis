package com.bakery.strategy;

import com.bakery.entity.Bread;
import com.bakery.state.ProductState;
import com.bakery.factory.BreadFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BakingStrategyTest {
    private Bread bread;

    @BeforeEach
    void setUp() {
        bread = BreadFactory.createWhiteBread("Test Bread", 2.5, 250);
        bread.setState(ProductState.PREPARING);
    }

    @Test
    void testConventionalBaking() {
        BakingStrategy strategy = new ConventionalBaking();

        assertAll(
                () -> assertEquals(35, strategy.getBakingTime()),
                () -> assertEquals(180, strategy.getTemperature())
        );

        strategy.bake(bread);
        assertEquals(ProductState.READY, bread.getState());
    }

    @Test
    void testConvectionBaking() {
        BakingStrategy strategy = new ConvectionBaking();

        assertAll(
                () -> assertEquals(25, strategy.getBakingTime()),
                () -> assertEquals(160, strategy.getTemperature())
        );

        strategy.bake(bread);
        assertEquals(ProductState.READY, bread.getState());
    }

    @Test
    void testSteamBaking() {
        BakingStrategy strategy = new SteamBaking();

        assertAll(
                () -> assertEquals(30, strategy.getBakingTime()),
                () -> assertEquals(200, strategy.getTemperature())
        );

        strategy.bake(bread);
        assertEquals(ProductState.READY, bread.getState());
    }
}