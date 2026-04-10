package com.bakery.repository;

public interface Specification<T> {
    boolean isSatisfiedBy(T item);
}