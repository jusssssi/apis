package com.bakery.observer;

import com.bakery.entity.Bread;
import com.bakery.entity.Customer;

public interface Subject {
    void registerObserver(CustomerObserver observer);
    void removeObserver(CustomerObserver observer);
    void notifyObservers(Bread bread);
}