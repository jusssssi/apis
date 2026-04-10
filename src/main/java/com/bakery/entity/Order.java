package com.bakery.entity;

import java.time.LocalDateTime;
import java.util.Objects;

public class Order {
    private final Long id;
    private final Customer customer;
    private final Bread bread;
    private final int quantity;
    private LocalDateTime orderDate;
    private OrderStatus status;

    public enum OrderStatus {
        RECEIVED, BAKING, READY, COMPLETED, CANCELLED
    }

    private Order(Builder builder) {
        this.id = builder.id;
        this.customer = builder.customer;
        this.bread = builder.bread;
        this.quantity = builder.quantity;
        this.orderDate = builder.orderDate;
        this.status = builder.status;
    }

    public static class Builder {
        private Long id;
        private Customer customer;
        private Bread bread;
        private int quantity;
        private LocalDateTime orderDate = LocalDateTime.now();
        private OrderStatus status = OrderStatus.RECEIVED;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder customer(Customer customer) {
            this.customer = customer;
            return this;
        }

        public Builder bread(Bread bread) {
            this.bread = bread;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder orderDate(LocalDateTime orderDate) {
            this.orderDate = orderDate;
            return this;
        }

        public Builder status(OrderStatus status) {
            this.status = status;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }

    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public Bread getBread() { return bread; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public OrderStatus getStatus() { return status; }

    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
    public void setStatus(OrderStatus status) { this.status = status; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Order order = (Order) obj;
        return quantity == order.quantity &&
                Objects.equals(id, order.id) &&
                Objects.equals(customer, order.customer) &&
                Objects.equals(bread, order.bread) &&
                Objects.equals(orderDate, order.orderDate) &&
                status == order.status;
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + (id != null ? id.hashCode() : 0);
        result = 31 * result + (customer != null ? customer.hashCode() : 0);
        result = 31 * result + (bread != null ? bread.hashCode() : 0);
        result = 31 * result + quantity;
        result = 31 * result + (orderDate != null ? orderDate.hashCode() : 0);
        result = 31 * result + (status != null ? status.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customer=" + customer.getName() +
                ", bread=" + bread.getName() +
                ", quantity=" + quantity +
                ", orderDate=" + orderDate +
                ", status=" + status +
                '}';
    }
}