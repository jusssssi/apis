package com.bakery.observer;

import com.bakery.entity.Bread;
import com.bakery.entity.Customer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CustomerObserver {
    private static final Logger logger = LogManager.getLogger(CustomerObserver.class);
    private final Customer customer;

    public CustomerObserver(Customer customer) {
        this.customer = customer;
    }

    public void update(Bread bread) {
        logger.info("Notification sent to {}: Fresh bread '{}' is now available!",
                customer.getName(), bread.getName());
        // Здесь можно добавить отправку email или SMS
    }

    public Customer getCustomer() {
        return customer;
    }
}