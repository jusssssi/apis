package com.bakery.entity;

import com.bakery.state.ProductState;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void testOrderBuilder() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .build();

        LocalDateTime now = LocalDateTime.now();

        Order order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(3)
                .orderDate(now)
                .status(Order.OrderStatus.RECEIVED)
                .build();

        assertAll(
                () -> assertEquals(1L, order.getId()),
                () -> assertEquals(customer, order.getCustomer()),
                () -> assertEquals(bread, order.getBread()),
                () -> assertEquals(3, order.getQuantity()),
                () -> assertEquals(now, order.getOrderDate()),
                () -> assertEquals(Order.OrderStatus.RECEIVED, order.getStatus())
        );
    }

    @Test
    void testOrderBuilderWithDefaultValues() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .build();

        Order order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .build();

        assertAll(
                () -> assertEquals(1L, order.getId()),
                () -> assertEquals(customer, order.getCustomer()),
                () -> assertEquals(bread, order.getBread()),
                () -> assertEquals(2, order.getQuantity()),
                () -> assertNotNull(order.getOrderDate()),
                () -> assertEquals(Order.OrderStatus.RECEIVED, order.getStatus())
        );
    }

    @Test
    void testOrderStatusTransition() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .build();

        Order order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .build();

        assertEquals(Order.OrderStatus.RECEIVED, order.getStatus());

        order.setStatus(Order.OrderStatus.BAKING);
        assertEquals(Order.OrderStatus.BAKING, order.getStatus());

        order.setStatus(Order.OrderStatus.READY);
        assertEquals(Order.OrderStatus.READY, order.getStatus());

        order.setStatus(Order.OrderStatus.COMPLETED);
        assertEquals(Order.OrderStatus.COMPLETED, order.getStatus());

        order.setStatus(Order.OrderStatus.CANCELLED);
        assertEquals(Order.OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    void testOrderEquals() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .build();

        LocalDateTime now = LocalDateTime.now();

        Order order1 = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .orderDate(now)
                .build();

        Order order2 = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .orderDate(now)
                .build();

        Order order3 = new Order.Builder()
                .id(2L)
                .customer(customer)
                .bread(bread)
                .quantity(3)
                .orderDate(now)
                .build();

        assertEquals(order1, order2);
        assertNotEquals(order1, order3);
    }

    @Test
    void testOrderHashCode() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .build();

        LocalDateTime now = LocalDateTime.now();

        Order order1 = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .orderDate(now)
                .build();

        Order order2 = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .orderDate(now)
                .build();

        assertEquals(order1.hashCode(), order2.hashCode());
    }

    @Test
    void testOrderToString() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .build();

        Order order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .build();

        String toString = order.toString();
        assertAll(
                () -> assertTrue(toString.contains("John")),
                () -> assertTrue(toString.contains("Baguette")),
                () -> assertTrue(toString.contains("2"))
        );
    }
}