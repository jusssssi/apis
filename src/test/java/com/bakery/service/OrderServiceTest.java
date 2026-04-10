package com.bakery.service;

import com.bakery.entity.*;
import com.bakery.state.ProductState;
import com.bakery.repository.Repository;
import com.bakery.strategy.ConventionalBaking;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {
    private Repository<Order> orderRepository;
    private OrderService orderService;
    private Order order;
    private Customer customer;
    private Bread bread;
    private LocalDateTime now;

    @BeforeEach
    void setUp() {
        orderRepository = new Repository<>();
        orderService = new OrderService(orderRepository);
        now = LocalDateTime.now();

        customer = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .build();

        bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)
                .build();

        order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .orderDate(now)
                .build();
    }

    @Test
    void testCreateOrder() {
        orderService.createOrder(order);

        assertEquals(1, orderRepository.getAll().size());
        assertEquals(order, orderRepository.getAll().get(0));
    }

    @Test
    void testBakeOrder() {
        orderService.createOrder(order);
        orderService.bakeOrder(order, new ConventionalBaking());

        assertAll(
                () -> assertEquals(Order.OrderStatus.READY, order.getStatus()),
                () -> assertEquals(ProductState.READY, bread.getState())
        );
    }

    @Test
    void testCancelLastBake() {
        orderService.createOrder(order);
        orderService.bakeOrder(order, new ConventionalBaking());
        assertEquals(Order.OrderStatus.READY, order.getStatus());

        orderService.cancelLastBake();

        assertAll(
                () -> assertEquals(Order.OrderStatus.RECEIVED, order.getStatus()),
                () -> assertEquals(ProductState.PREPARING, bread.getState())
        );
    }

    @Test
    void testGetAllOrders() {
        orderService.createOrder(order);

        Order order2 = new Order.Builder()
                .id(2L)
                .customer(customer)
                .bread(bread)
                .quantity(1)
                .orderDate(now)
                .build();
        orderService.createOrder(order2);

        assertEquals(2, orderService.getAllOrders().size());
    }

    @Test
    void testGetOrdersSorted() {
        orderService.createOrder(order);

        Order order2 = new Order.Builder()
                .id(2L)
                .customer(customer)
                .bread(bread)
                .quantity(1)
                .orderDate(now)
                .build();
        orderService.createOrder(order2);

        List<Order> sorted = orderService.getOrdersSorted(Comparator.comparing(Order::getQuantity).reversed());

        assertEquals(2, sorted.get(0).getQuantity());
        assertEquals(1, sorted.get(1).getQuantity());
    }

    @Test
    void testFindOrderById() {
        orderService.createOrder(order);

        Order found = orderService.findOrderById(1L);
        assertEquals(order, found);
    }

    @Test
    void testFindOrderByIdNotFound() {
        assertNull(orderService.findOrderById(999L));
    }

    @Test
    void testBakeNonExistentOrder() {
        assertDoesNotThrow(() -> {
            orderService.bakeOrder(order, new ConventionalBaking());
        });
    }
}