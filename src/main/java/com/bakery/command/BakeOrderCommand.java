package com.bakery.command;

import com.bakery.entity.Order;
import com.bakery.state.ProductState;
import com.bakery.strategy.BakingStrategy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BakeOrderCommand implements Command {
    private static final Logger logger = LogManager.getLogger(BakeOrderCommand.class);
    private final OrderReceiver receiver;
    private final Order order;
    private final BakingStrategy strategy;

    public BakeOrderCommand(OrderReceiver receiver, Order order, BakingStrategy strategy) {
        this.receiver = receiver;
        this.order = order;
        this.strategy = strategy;
    }

    @Override
    public void execute() {
        logger.info("Executing bake command for order #{}", order.getId());
        receiver.bakeOrder(order, strategy);
    }

    @Override
    public void undo() {
        logger.info("Undoing bake command for order #{}", order.getId());
        order.setStatus(Order.OrderStatus.RECEIVED);
        order.getBread().setState(ProductState.PREPARING);
        logger.info("Order #{} status reverted to RECEIVED", order.getId());
    }
}