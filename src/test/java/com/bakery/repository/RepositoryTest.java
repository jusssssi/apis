package com.bakery.repository;

import com.bakery.entity.Bread;
import com.bakery.state.ProductState;
import com.bakery.repository.specification.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RepositoryTest {
    private Repository<Bread> repository;
    private Bread whiteBread;
    private Bread ryeBread;
    private Bread wheatBread;
    private LocalDateTime now;

    @BeforeEach
    void setUp() {
        repository = new Repository<>();
        now = LocalDateTime.now();

        whiteBread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)
                .state(ProductState.READY)
                .build();

        ryeBread = new Bread.Builder()
                .id(2L)
                .name("Rye Loaf")
                .price(3.0)
                .flourType("Rye")
                .weight(500)
                .productionDate(now)
                .state(ProductState.BAKING)
                .build();

        wheatBread = new Bread.Builder()
                .id(3L)
                .name("Whole Wheat")
                .price(3.5)
                .flourType("Whole Wheat")
                .weight(400)
                .productionDate(now)
                .state(ProductState.PREPARING)
                .build();

        repository.add(whiteBread);
        repository.add(ryeBread);
        repository.add(wheatBread);
    }

    @Test
    void testAddAndGetAll() {
        assertEquals(3, repository.getAll().size());
        assertTrue(repository.getAll().contains(whiteBread));
        assertTrue(repository.getAll().contains(ryeBread));
        assertTrue(repository.getAll().contains(wheatBread));
    }

    @Test
    void testRemove() {
        repository.remove(whiteBread);
        assertEquals(2, repository.getAll().size());
        assertFalse(repository.getAll().contains(whiteBread));
    }

    @Test
    void testClear() {
        repository.clear();
        assertEquals(0, repository.getAll().size());
    }

    @Test
    void testQueryByFlourType() {
        Specification<Bread> spec = new BreadByFlourTypeSpecification("Rye");
        List<Bread> result = repository.query(spec);

        assertEquals(1, result.size());
        assertEquals("Rye Loaf", result.get(0).getName());
    }

    @Test
    void testQueryByState() {
        Specification<Bread> spec = new BreadByStateSpecification(ProductState.READY);
        List<Bread> result = repository.query(spec);

        assertEquals(1, result.size());
        assertEquals("Baguette", result.get(0).getName());
    }

    @Test
    void testQueryByPriceRange() {
        Specification<Bread> spec = new BreadByPriceRangeSpecification(2.0, 3.0);
        List<Bread> result = repository.query(spec);

        assertEquals(2, result.size());
    }

    @Test
    void testQueryByName() {
        Specification<Bread> spec = new BreadByNameSpecification("Rye Loaf");
        List<Bread> result = repository.query(spec);

        assertEquals(1, result.size());
        assertEquals("Rye Loaf", result.get(0).getName());
    }

    @Test
    void testQueryByWeightRange() {
        Specification<Bread> spec = new BreadByWeightRangeSpecification(300, 450);
        List<Bread> result = repository.query(spec);

        assertEquals(1, result.size());
        assertEquals("Whole Wheat", result.get(0).getName());
    }

    @Test
    void testSortByName() {
        List<Bread> sorted = repository.sort(Comparator.comparing(Bread::getName));

        assertEquals("Baguette", sorted.get(0).getName());
        assertEquals("Rye Loaf", sorted.get(1).getName());
        assertEquals("Whole Wheat", sorted.get(2).getName());
    }

    @Test
    void testSortByPrice() {
        List<Bread> sorted = repository.sort(Comparator.comparing(Bread::getPrice));

        assertEquals(2.5, sorted.get(0).getPrice());
        assertEquals(3.0, sorted.get(1).getPrice());
        assertEquals(3.5, sorted.get(2).getPrice());
    }

    @Test
    void testSortByPriceDescending() {
        List<Bread> sorted = repository.sort(Comparator.comparing(Bread::getPrice).reversed());

        assertEquals(3.5, sorted.get(0).getPrice());
        assertEquals(3.0, sorted.get(1).getPrice());
        assertEquals(2.5, sorted.get(2).getPrice());
    }

    @Test
    void testSortByWeight() {
        List<Bread> sorted = repository.sort(Comparator.comparing(Bread::getWeight));

        assertEquals(250, sorted.get(0).getWeight());
        assertEquals(400, sorted.get(1).getWeight());
        assertEquals(500, sorted.get(2).getWeight());
    }
}