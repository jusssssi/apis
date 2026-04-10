package com.bakery;

import com.bakery.entity.*;
import com.bakery.factory.BreadFactory;
import com.bakery.observer.BakeryNotifier;
import com.bakery.observer.CustomerObserver;
import com.bakery.repository.Repository;
import com.bakery.repository.Specification;
import com.bakery.repository.specification.*;
import com.bakery.service.BakeryService;
import com.bakery.service.OrderService;
import com.bakery.state.ProductState;
import com.bakery.strategy.ConvectionBaking;
import com.bakery.strategy.ConventionalBaking;
import com.bakery.strategy.SteamBaking;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Comparator;

public class BakeryApplication {
    private static final Logger logger = LogManager.getLogger(BakeryApplication.class);
    private static Repository<Bread> breadRepo = new Repository<>();
    private static Repository<Order> orderRepo = new Repository<>();
    private static BakeryNotifier notifier = new BakeryNotifier();
    private static BakeryService bakeryService = new BakeryService(breadRepo, notifier);
    private static OrderService orderService = new OrderService(orderRepo);

    public static void main(String[] args) {
        logger.info("=== ПЕКАРНЯ: СИСТЕМА УПРАВЛЕНИЯ ПРОИЗВОДСТВОМ ===");

        // 1. FACTORY METHOD - создание хлеба
        System.out.println("\n 1. СОЗДАНИЕ ХЛЕБА (Factory Method):");
        Bread baguette = BreadFactory.createWhiteBread("Багет", 2.5, 250);
        Bread rye = BreadFactory.createRyeBread("Ржаной", 3.0, 500);
        Bread wheat = BreadFactory.createWholeWheatBread("Цельнозерновой", 3.5, 400);

        breadRepo.add(baguette);
        breadRepo.add(rye);
        breadRepo.add(wheat);
        System.out.println("    Создано: " + baguette.getName() + ", " + rye.getName() + ", " + wheat.getName());

        // 2. OBSERVER - уведомление клиентов
        System.out.println("\n 2. УВЕДОМЛЕНИЕ КЛИЕНТОВ (Observer):");
        Customer customer1 = new Customer.Builder().id(1L).name("Иван").email("ivan@mail.com").build();
        Customer customer2 = new Customer.Builder().id(2L).name("Мария").email("maria@mail.com").build();

        bakeryService.registerCustomer(new CustomerObserver(customer1));
        bakeryService.registerCustomer(new CustomerObserver(customer2));

        wheat.setState(ProductState.READY);
        bakeryService.notifyAboutFreshBread(wheat);
        System.out.println("    Уведомления отправлены");

        // 3. STRATEGY - методы выпекания
        System.out.println("\n 3. МЕТОДЫ ВЫПЕКАНИЯ (Strategy):");
        System.out.println("   - Обычный: 35 мин, 180°C");
        new ConventionalBaking().bake(baguette);
        System.out.println("   - Конвекция: 25 мин, 160°C");
        new ConvectionBaking().bake(rye);
        System.out.println("   - Паровой: 30 мин, 200°C");
        new SteamBaking().bake(wheat);

        // 4. COMMAND - управление заказами
        System.out.println("\n 4. УПРАВЛЕНИЕ ЗАКАЗАМИ (Command):");
        Order order = new Order.Builder()
                .id(1L)
                .customer(customer1)
                .bread(baguette)
                .quantity(2)
                .build();

        orderService.createOrder(order);
        System.out.println("    Заказ #1 создан, статус: " + order.getStatus());

        orderService.bakeOrder(order, new ConventionalBaking());
        System.out.println("    Заказ выполнен, статус: " + order.getStatus());

        // 5. REPOSITORY & SPECIFICATION - поиск и фильтрация
        System.out.println("\n 5. ПОИСК И ФИЛЬТРАЦИЯ (Specification):");

        Specification<Bread> ryeSpec = new BreadByFlourTypeSpecification("Rye");
        System.out.println("   Ржаной хлеб: " + breadRepo.query(ryeSpec).size() + " шт");

        Specification<Bread> priceSpec = new BreadByPriceRangeSpecification(2.0, 3.0);
        System.out.println("   Хлеб до 3€: " + breadRepo.query(priceSpec).size() + " шт");

        Specification<Bread> stateSpec = new BreadByStateSpecification(ProductState.READY);
        System.out.println("   Готовый хлеб: " + breadRepo.query(stateSpec).size() + " шт");

        // 6. СОРТИРОВКА
        System.out.println("\n 6. СОРТИРОВКА:");
        System.out.println("   По цене (возрастание):");
        breadRepo.sort(Comparator.comparing(Bread::getPrice))
                .forEach(b -> System.out.println("   - " + b.getName() + ": " + b.getPrice() + "€"));

        logger.info("=== ПРИЛОЖЕНИЕ ЗАВЕРШЕНО ===");
    }
}