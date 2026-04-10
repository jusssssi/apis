package com.bakery.service;

import com.bakery.entity.Bread;
import com.bakery.state.ProductState;
import com.bakery.exception.ProductNotFoundException;
import com.bakery.observer.BakeryNotifier;
import com.bakery.observer.CustomerObserver;
import com.bakery.repository.Repository;
import com.bakery.repository.specification.BreadByStateSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Comparator;
import java.util.List;

public class BakeryService {
    private static final Logger logger = LogManager.getLogger(BakeryService.class);
    private final Repository<Bread> breadRepository;
    private final BakeryNotifier notifier;

    public BakeryService(Repository<Bread> breadRepository, BakeryNotifier notifier) {
        this.breadRepository = breadRepository;
        this.notifier = notifier;
    }

    public void addBread(Bread bread) {
        logger.info("Adding bread to repository: {}", bread.getName());
        breadRepository.add(bread);
    }

    public Bread findBreadById(Long id) {
        return breadRepository.getAll().stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Bread not found with id: " + id));
    }

    public List<Bread> getAvailableBreads() {
        return breadRepository.query(new BreadByStateSpecification(ProductState.READY));
    }

    public List<Bread> getAllBreadsSorted(Comparator<Bread> comparator) {
        return breadRepository.sort(comparator);
    }

    public void notifyAboutFreshBread(Bread bread) {
        logger.info("Notifying about fresh bread: {}", bread.getName());
        notifier.notifyObservers(bread);
    }

    public void registerCustomer(CustomerObserver observer) {
        notifier.registerObserver(observer);
    }
}