package com.bakery.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void testCustomerBuilder() {
        Customer customer = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .phone("123-456-7890")
                .build();

        assertAll(
                () -> assertEquals(1L, customer.getId()),
                () -> assertEquals("John Doe", customer.getName()),
                () -> assertEquals("john@example.com", customer.getEmail()),
                () -> assertEquals("123-456-7890", customer.getPhone())
        );
    }

    @Test
    void testCustomerBuilderWithMinimalFields() {
        Customer customer = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .build();

        assertAll(
                () -> assertEquals(1L, customer.getId()),
                () -> assertEquals("John Doe", customer.getName()),
                () -> assertNull(customer.getEmail()),
                () -> assertNull(customer.getPhone())
        );
    }

    @Test
    void testCustomerSetters() {
        Customer customer = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .build();

        customer.setEmail("new@example.com");
        customer.setPhone("098-765-4321");

        assertAll(
                () -> assertEquals("new@example.com", customer.getEmail()),
                () -> assertEquals("098-765-4321", customer.getPhone())
        );
    }

    @Test
    void testCustomerEquals() {
        Customer customer1 = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .build();

        Customer customer2 = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .build();

        Customer customer3 = new Customer.Builder()
                .id(2L)
                .name("Jane Doe")
                .build();

        Customer customer4 = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .email("different@example.com")
                .build();

        assertEquals(customer1, customer2);
        assertNotEquals(customer1, customer3);
        assertNotEquals(customer1, customer4);
    }

    @Test
    void testCustomerHashCode() {
        Customer customer1 = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .build();

        Customer customer2 = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .build();

        assertEquals(customer1.hashCode(), customer2.hashCode());
    }

    @Test
    void testCustomerToString() {
        Customer customer = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .phone("123-456-7890")
                .build();

        String toString = customer.toString();
        assertAll(
                () -> assertTrue(toString.contains("John Doe")),
                () -> assertTrue(toString.contains("john@example.com")),
                () -> assertTrue(toString.contains("123-456-7890"))
        );
    }
}