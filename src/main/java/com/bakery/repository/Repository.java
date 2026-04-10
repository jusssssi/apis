package com.bakery.repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Repository<T> {
    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public void addAll(List<T> items) {
        this.items.addAll(items);
    }

    public void remove(T item) {
        items.remove(item);
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public List<T> query(Specification<T> specification) {
        return items.stream()
                .filter(specification::isSatisfiedBy)
                .collect(Collectors.toList());
    }

    public List<T> sort(Comparator<T> comparator) {
        return items.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    public void clear() {
        items.clear();
    }
}