package com.bakery.observer;

import com.bakery.entity.Bread;
import com.bakery.entity.Customer;
import com.bakery.factory.BreadFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BakeryNotifierTest {
    private BakeryNotifier notifier;
    private CustomerObserver observer1;
    private CustomerObserver observer2;
    private Bread bread;

    @BeforeEach
    void setUp() {
        notifier = new BakeryNotifier();

        Customer customer1 = new Customer.Builder().id(1L).name("John").build();
        Customer customer2 = new Customer.Builder().id(2L).name("Jane").build();

        observer1 = new CustomerObserver(customer1);
        observer2 = new CustomerObserver(customer2);

        bread = BreadFactory.createWhiteBread("Baguette", 2.5, 250);
    }

    @Test
    void testRegisterObserver() {
        notifier.registerObserver(observer1);
        notifier.registerObserver(observer2);

        assertDoesNotThrow(() -> notifier.notifyObservers(bread));
    }

    @Test
    void testRemoveObserver() {
        notifier.registerObserver(observer1);
        notifier.registerObserver(observer2);
        notifier.removeObserver(observer1);

        assertDoesNotThrow(() -> notifier.notifyObservers(bread));
    }

    @Test
    void testNotifyObservers() {
        notifier.registerObserver(observer1);
        notifier.registerObserver(observer2);

        assertDoesNotThrow(() -> notifier.notifyObservers(bread));
    }

    @Test
    void testGetCustomer() {
        assertEquals("John", observer1.getCustomer().getName());
        assertEquals("Jane", observer2.getCustomer().getName());
    }

    @Test
    void testRemoveNonExistentObserver() {
        notifier.removeObserver(observer1);
        assertDoesNotThrow(() -> notifier.notifyObservers(bread));
    }
}