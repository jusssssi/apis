package com.bakery.service;

import com.bakery.entity.Bread;
import com.bakery.entity.Customer;
import com.bakery.state.ProductState;
import com.bakery.exception.ProductNotFoundException;
import com.bakery.factory.BreadFactory;
import com.bakery.observer.BakeryNotifier;
import com.bakery.observer.CustomerObserver;
import com.bakery.repository.Repository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BakeryServiceTest {
    private Repository<Bread> breadRepository;
    private BakeryNotifier notifier;
    private BakeryService bakeryService;
    private Bread bread;
    private LocalDateTime now;

    @BeforeEach
    void setUp() {
        breadRepository = new Repository<>();
        notifier = new BakeryNotifier();
        bakeryService = new BakeryService(breadRepository, notifier);
        now = LocalDateTime.now();

        bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)
                .build();
    }

    @Test
    void testAddBread() {
        bakeryService.addBread(bread);
        assertEquals(1, breadRepository.getAll().size());
        assertTrue(breadRepository.getAll().contains(bread));
    }

    @Test
    void testFindBreadById() {
        bakeryService.addBread(bread);
        Bread found = bakeryService.findBreadById(bread.getId());
        assertEquals(bread, found);
    }

    @Test
    void testFindBreadByIdNotFound() {
        assertThrows(ProductNotFoundException.class, () -> {
            bakeryService.findBreadById(999L);
        });
    }

    @Test
    void testGetAvailableBreads() {
        bread.setState(ProductState.READY);
        bakeryService.addBread(bread);

        Bread bread2 = new Bread.Builder()
                .id(2L)
                .name("Rye")
                .price(3.0)
                .flourType("Rye")
                .weight(500)
                .productionDate(now)
                .state(ProductState.BAKING)
                .build();
        bakeryService.addBread(bread2);

        List<Bread> available = bakeryService.getAvailableBreads();

        assertEquals(1, available.size());
        assertEquals(ProductState.READY, available.get(0).getState());
    }

    @Test
    void testGetAllBreadsSorted() {
        bakeryService.addBread(bread);

        Bread rye = new Bread.Builder()
                .id(2L)
                .name("Rye")
                .price(3.0)
                .flourType("Rye")
                .weight(500)
                .productionDate(now)
                .build();
        bakeryService.addBread(rye);

        Bread wheat = new Bread.Builder()
                .id(3L)
                .name("Wheat")
                .price(3.5)
                .flourType("Whole Wheat")
                .weight(400)
                .productionDate(now)
                .build();
        bakeryService.addBread(wheat);

        List<Bread> sorted = bakeryService.getAllBreadsSorted(Comparator.comparing(Bread::getName));

        assertEquals("Baguette", sorted.get(0).getName());
        assertEquals("Rye", sorted.get(1).getName());
        assertEquals("Wheat", sorted.get(2).getName());
    }

    @Test
    void testRegisterCustomer() {
        Customer customer = new Customer.Builder().id(1L).name("John").build();
        CustomerObserver observer = new CustomerObserver(customer);

        bakeryService.registerCustomer(observer);
        bakeryService.notifyAboutFreshBread(bread);

        assertDoesNotThrow(() -> bakeryService.notifyAboutFreshBread(bread));
    }
}