package com.bakery.command;

import com.bakery.state.ProductState;
import com.bakery.entity.*;
import com.bakery.factory.BreadFactory;
import com.bakery.strategy.ConventionalBaking;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CommandTest {
    private Order order;
    private OrderReceiver receiver;
    private OrderInvoker invoker;
    private Customer customer;
    private Bread bread;

    @BeforeEach
    void setUp() {
        customer = new Customer.Builder().id(1L).name("John").build();
        bread = BreadFactory.createWhiteBread("Baguette", 2.5, 250);

        order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .build();

        receiver = new OrderReceiver();
        invoker = new OrderInvoker();
    }

    @Test
    void testBakeOrderCommand() {
        BakeOrderCommand command = new BakeOrderCommand(receiver, order, new ConventionalBaking());

        assertEquals(Order.OrderStatus.RECEIVED, order.getStatus());
        assertEquals(ProductState.PREPARING, order.getBread().getState());

        command.execute();

        assertAll(
                () -> assertEquals(Order.OrderStatus.READY, order.getStatus()),
                () -> assertEquals(ProductState.READY, order.getBread().getState())
        );
    }

    @Test
    void testUndoCommand() {
        BakeOrderCommand command = new BakeOrderCommand(receiver, order, new ConventionalBaking());

        command.execute();
        assertEquals(Order.OrderStatus.READY, order.getStatus());

        command.undo();

        assertAll(
                () -> assertEquals(Order.OrderStatus.RECEIVED, order.getStatus()),
                () -> assertEquals(ProductState.PREPARING, order.getBread().getState())
        );
    }

    @Test
    void testInvoker() {
        BakeOrderCommand command = new BakeOrderCommand(receiver, order, new ConventionalBaking());

        invoker.executeCommand(command);
        assertEquals(Order.OrderStatus.READY, order.getStatus());

        invoker.undoLastCommand();
        assertEquals(Order.OrderStatus.RECEIVED, order.getStatus());
    }

    @Test
    void testInvokerWithNoCommands() {
        assertDoesNotThrow(() -> invoker.undoLastCommand());
    }

    @Test
    void testMultipleCommands() {
        BakeOrderCommand command1 = new BakeOrderCommand(receiver, order, new ConventionalBaking());

        invoker.executeCommand(command1);
        assertEquals(Order.OrderStatus.READY, order.getStatus());

        invoker.undoLastCommand();
        assertEquals(Order.OrderStatus.RECEIVED, order.getStatus());

        invoker.undoLastCommand(); // второй раз - нет команд
        assertEquals(Order.OrderStatus.RECEIVED, order.getStatus());
    }
}