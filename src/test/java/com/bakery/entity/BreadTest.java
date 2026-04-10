package com.bakery.entity;

import com.bakery.state.ProductState;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class BreadTest {

    @Test
    void testBreadBuilder() {
        LocalDateTime now = LocalDateTime.now();

        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)  // фиксируем время
                .build();

        assertAll(
                () -> assertEquals(1L, bread.getId()),
                () -> assertEquals("Baguette", bread.getName()),
                () -> assertEquals(2.5, bread.getPrice()),
                () -> assertEquals("White", bread.getFlourType()),
                () -> assertEquals(250, bread.getWeight()),
                () -> assertEquals(ProductState.PREPARING, bread.getState()),
                () -> assertEquals(now, bread.getProductionDate())
        );
    }

    @Test
    void testBreadSetters() {
        LocalDateTime now = LocalDateTime.now();

        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)
                .build();

        bread.setPrice(3.0);
        bread.setState(ProductState.READY);
        LocalDateTime newDate = LocalDateTime.now();
        bread.setProductionDate(newDate);

        assertAll(
                () -> assertEquals(3.0, bread.getPrice()),
                () -> assertEquals(ProductState.READY, bread.getState()),
                () -> assertEquals(newDate, bread.getProductionDate())
        );
    }

    @Test
    void testBreadEquals() {
        LocalDateTime now = LocalDateTime.now();  // одинаковое время для обоих

        Bread bread1 = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)
                .build();

        Bread bread2 = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)
                .build();

        Bread bread3 = new Bread.Builder()
                .id(2L)
                .name("Rye")
                .price(3.0)
                .flourType("Rye")
                .weight(500)
                .productionDate(now)
                .build();

        assertEquals(bread1, bread2);
        assertNotEquals(bread1, bread3);

        // Проверяем, что разные даты делают объекты неравными
        Bread bread4 = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(LocalDateTime.now().plusDays(1))
                .build();

        assertNotEquals(bread1, bread4);
    }

    @Test
    void testBreadHashCode() {
        LocalDateTime now = LocalDateTime.now();

        Bread bread1 = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)
                .build();

        Bread bread2 = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)
                .build();

        assertEquals(bread1.hashCode(), bread2.hashCode());
    }

    @Test
    void testBreadToString() {
        LocalDateTime now = LocalDateTime.now();

        Bread bread = new Bread.Builder()
                .id(1L)
                .name("Baguette")
                .price(2.5)
                .flourType("White")
                .weight(250)
                .productionDate(now)
                .build();

        String toString = bread.toString();
        assertAll(
                () -> assertTrue(toString.contains("Baguette")),
                () -> assertTrue(toString.contains("White")),
                () -> assertTrue(toString.contains("250")),
                () -> assertTrue(toString.contains(now.toString().substring(0, 19))) // проверяем дату без миллисекунд
        );
    }
}