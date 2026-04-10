package com.bakery.observer;

import com.bakery.entity.Bread;
import com.bakery.entity.Customer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class BakeryNotifier implements Subject {
    private static final Logger logger = LogManager.getLogger(BakeryNotifier.class);
    private List<CustomerObserver> observers = new ArrayList<>();

    @Override
    public void registerObserver(CustomerObserver observer) {
        observers.add(observer);
        logger.info("Observer registered: {}", observer.getCustomer().getName());
    }

    @Override
    public void removeObserver(CustomerObserver observer) {
        observers.remove(observer);
        logger.info("Observer removed: {}", observer.getCustomer().getName());
    }

    @Override
    public void notifyObservers(Bread bread) {
        logger.info("Notifying {} observers about fresh bread: {}", observers.size(), bread.getName());
        observers.forEach(observer -> observer.update(bread));
    }
}