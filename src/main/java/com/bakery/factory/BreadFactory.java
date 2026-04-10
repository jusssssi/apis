package com.bakery.factory;

import com.bakery.entity.Bread;
import com.bakery.exception.ValidationException;
import com.bakery.validator.BreadValidator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BreadFactory {
    private static final Logger logger = LogManager.getLogger(BreadFactory.class);
    private static long idCounter = 1;

    public static Bread createWhiteBread(String name, double price, double weight) {
        logger.info("Creating white bread: {}", name);

        Bread bread = new Bread.Builder()
                .id(idCounter++)
                .name(name)
                .price(price)
                .flourType("White")
                .weight(weight)
                .build();

        BreadValidator.validate(bread);
        return bread;
    }

    public static Bread createRyeBread(String name, double price, double weight) {
        logger.info("Creating rye bread: {}", name);

        Bread bread = new Bread.Builder()
                .id(idCounter++)
                .name(name)
                .price(price)
                .flourType("Rye")
                .weight(weight)
                .build();

        BreadValidator.validate(bread);
        return bread;
    }

    public static Bread createWholeWheatBread(String name, double price, double weight) {
        logger.info("Creating whole wheat bread: {}", name);

        Bread bread = new Bread.Builder()
                .id(idCounter++)
                .name(name)
                .price(price)
                .flourType("Whole Wheat")
                .weight(weight)
                .build();

        BreadValidator.validate(bread);
        return bread;
    }

    public static Bread createBread(String flourType, String name, double price, double weight) {
        logger.info("Creating {} bread: {}", flourType, name);

        Bread bread = new Bread.Builder()
                .id(idCounter++)
                .name(name)
                .price(price)
                .flourType(flourType)
                .weight(weight)
                .build();

        BreadValidator.validate(bread);
        return bread;
    }
}