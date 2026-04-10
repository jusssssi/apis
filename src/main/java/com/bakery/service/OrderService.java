package com.bakery.service;

import com.bakery.command.BakeOrderCommand;
import com.bakery.command.OrderInvoker;
import com.bakery.command.OrderReceiver;
import com.bakery.entity.Order;
import com.bakery.repository.Repository;
import com.bakery.strategy.BakingStrategy;
import com.bakery.validator.OrderValidator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Comparator;
import java.util.List;

public class OrderService {
    private static final Logger logger = LogManager.getLogger(OrderService.class);
    private final Repository<Order> orderRepository;
    private final OrderReceiver receiver;
    private final OrderInvoker invoker;

    public OrderService(Repository<Order> orderRepository) {
        this.orderRepository = orderRepository;
        this.receiver = new OrderReceiver();
        this.invoker = new OrderInvoker();
    }

    public void createOrder(Order order) {
        OrderValidator.validate(order);
        logger.info("Creating new order #{} for customer: {}", order.getId(), order.getCustomer().getName());
        orderRepository.add(order);
    }

    public void bakeOrder(Order order, BakingStrategy strategy) {
        logger.info("Processing order #{}", order.getId());
        BakeOrderCommand command = new BakeOrderCommand(receiver, order, strategy);
        invoker.executeCommand(command);
    }

    public void cancelLastBake() {
        logger.info("Cancelling last bake operation");
        invoker.undoLastCommand();
    }

    public List<Order> getAllOrders() {
        return orderRepository.getAll();
    }

    public List<Order> getOrdersSorted(Comparator<Order> comparator) {
        return orderRepository.sort(comparator);
    }

    public Order findOrderById(Long id) {
        return orderRepository.getAll().stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}