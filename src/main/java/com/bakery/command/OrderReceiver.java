package com.bakery.command;

import com.bakery.entity.Order;
import com.bakery.strategy.BakingStrategy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OrderReceiver {
    private static final Logger logger = LogManager.getLogger(OrderReceiver.class);

    public void bakeOrder(Order order, BakingStrategy strategy) {
        logger.info("Baking order #{} with {} strategy", order.getId(), strategy.getClass().getSimpleName());
        order.setStatus(Order.OrderStatus.BAKING);
        strategy.bake(order.getBread());
        order.setStatus(Order.OrderStatus.READY);
        logger.info("Order #{} is ready for pickup", order.getId());
    }
}