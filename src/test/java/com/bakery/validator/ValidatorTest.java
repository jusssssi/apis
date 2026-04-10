package com.bakery.validator;

import com.bakery.entity.Bread;
import com.bakery.entity.Customer;
import com.bakery.entity.Order;
import com.bakery.exception.ValidationException;
import com.bakery.factory.BreadFactory;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {

    // Bread Validator Tests
    @Test
    void testBreadValidatorValid() {
        Bread bread = BreadFactory.createWhiteBread("Baguette", 2.5, 250);
        assertDoesNotThrow(() -> BreadValidator.validate(bread));
    }

    @Test
    void testBreadValidatorNull() {
        assertThrows(ValidationException.class, () -> BreadValidator.validate(null));
    }

    @Test
    void testBreadValidatorEmptyName() {
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(LocalDateTime.now())
                .build();

        assertThrows(ValidationException.class, () -> BreadValidator.validate(bread));
    }

    @Test
    void testBreadValidatorNegativePrice() {
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(-2.5)
                .flourType("White")
                .weight(250)
                .productionDate(LocalDateTime.now())
                .build();

        assertThrows(ValidationException.class, () -> BreadValidator.validate(bread));
    }

    @Test
    void testBreadValidatorZeroPrice() {
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(0)
                .flourType("White")
                .weight(250)
                .productionDate(LocalDateTime.now())
                .build();

        assertThrows(ValidationException.class, () -> BreadValidator.validate(bread));
    }

    @Test
    void testBreadValidatorZeroWeight() {
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(0)
                .productionDate(LocalDateTime.now())
                .build();

        assertThrows(ValidationException.class, () -> BreadValidator.validate(bread));
    }

    @Test
    void testBreadValidatorEmptyFlourType() {
        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("")
                .weight(250)
                .productionDate(LocalDateTime.now())
                .build();

        assertThrows(ValidationException.class, () -> BreadValidator.validate(bread));
    }

    // Customer Validator Tests
    @Test
    void testCustomerValidatorValid() {
        Customer customer = new Customer.Builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .build();

        assertDoesNotThrow(() -> CustomerValidator.validate(customer));
    }

    @Test
    void testCustomerValidatorNull() {
        assertThrows(ValidationException.class, () -> CustomerValidator.validate(null));
    }

    @Test
    void testCustomerValidatorEmptyName() {
        Customer customer = new Customer.Builder()
                .id(1L)
                .name("")
                .build();

        assertThrows(ValidationException.class, () -> CustomerValidator.validate(customer));
    }

    @Test
    void testCustomerValidatorInvalidEmail() {
        Customer customer = new Customer.Builder()
                .id(1L)
                .name("John")
                .email("invalid-email")
                .build();

        assertThrows(ValidationException.class, () -> CustomerValidator.validate(customer));
    }

    @Test
    void testCustomerValidatorNullEmail() {
        Customer customer = new Customer.Builder()
                .id(1L)
                .name("John")
                .email(null)
                .build();

        assertDoesNotThrow(() -> CustomerValidator.validate(customer));
    }

    // Order Validator Tests
    @Test
    void testOrderValidatorValid() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        Bread bread = BreadFactory.createWhiteBread("Baguette", 2.5, 250);

        Order order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(2)
                .build();

        assertDoesNotThrow(() -> OrderValidator.validate(order));
    }

    @Test
    void testOrderValidatorNull() {
        assertThrows(ValidationException.class, () -> OrderValidator.validate(null));
    }

    @Test
    void testOrderValidatorNoCustomer() {
        Bread bread = BreadFactory.createWhiteBread("Baguette", 2.5, 250);

        Order order = new Order.Builder()
                .id(1L)
                .bread(bread)
                .quantity(2)
                .build();

        assertThrows(ValidationException.class, () -> OrderValidator.validate(order));
    }

    @Test
    void testOrderValidatorNoBread() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();

        Order order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .quantity(2)
                .build();

        assertThrows(ValidationException.class, () -> OrderValidator.validate(order));
    }

    @Test
    void testOrderValidatorNegativeQuantity() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        Bread bread = BreadFactory.createWhiteBread("Baguette", 2.5, 250);

        Order order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(-1)
                .build();

        assertThrows(ValidationException.class, () -> OrderValidator.validate(order));
    }

    @Test
    void testOrderValidatorZeroQuantity() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        Bread bread = BreadFactory.createWhiteBread("Baguette", 2.5, 250);

        Order order = new Order.Builder()
                .id(1L)
                .customer(customer)
                .bread(bread)
                .quantity(0)
                .build();

        assertThrows(ValidationException.class, () -> OrderValidator.validate(order));
    }
}