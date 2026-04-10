package com.bakery.entity;

import com.bakery.state.ProductState;
import java.time.LocalDateTime;
import java.util.Objects;

public abstract class BakeryProduct {
    private final Long id;
    private final String name;
    private double price;
    private LocalDateTime productionDate;
    private ProductState state;

    protected BakeryProduct(Builder<?> builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.price = builder.price;
        this.productionDate = builder.productionDate;
        this.state = builder.state;
    }

    public abstract static class Builder<T extends Builder<T>> {
        private Long id;
        private String name;
        private double price;
        private LocalDateTime productionDate = LocalDateTime.now();
        private ProductState state = ProductState.PREPARING;

        @SuppressWarnings("unchecked")
        public T id(Long id) {
            this.id = id;
            return (T) this;
        }

        @SuppressWarnings("unchecked")
        public T name(String name) {
            this.name = name;
            return (T) this;
        }

        @SuppressWarnings("unchecked")
        public T price(double price) {
            this.price = price;
            return (T) this;
        }

        @SuppressWarnings("unchecked")
        public T productionDate(LocalDateTime productionDate) {
            this.productionDate = productionDate;
            return (T) this;
        }

        @SuppressWarnings("unchecked")
        public T state(ProductState state) {
            this.state = state;
            return (T) this;
        }

        protected abstract T self();
        public abstract BakeryProduct build();
    }

    // Геттеры
    public Long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public LocalDateTime getProductionDate() { return productionDate; }
    public ProductState getState() { return state; }

    // Сеттеры
    public void setPrice(double price) { this.price = price; }
    public void setProductionDate(LocalDateTime productionDate) { this.productionDate = productionDate; }
    public void setState(ProductState state) { this.state = state; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BakeryProduct that = (BakeryProduct) obj;
        return Double.compare(that.price, price) == 0 &&
                Objects.equals(id, that.id) &&
                Objects.equals(name, that.name) &&
                Objects.equals(productionDate, that.productionDate) &&
                state == that.state;
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + (id != null ? id.hashCode() : 0);
        result = 31 * result + (name != null ? name.hashCode() : 0);
        long priceBits = Double.doubleToLongBits(price);
        result = 31 * result + (int)(priceBits ^ (priceBits >>> 32));
        result = 31 * result + (productionDate != null ? productionDate.hashCode() : 0);
        result = 31 * result + (state != null ? state.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", productionDate=" + productionDate +
                ", state=" + state +
                '}';
    }
}