package com.bakery.entity;

import java.util.Objects;

public class Bread extends BakeryProduct {
    private final String flourType;
    private final double weight;

    private Bread(Builder builder) {
        super(builder);
        this.flourType = builder.flourType;
        this.weight = builder.weight;
    }

    public static class Builder extends BakeryProduct.Builder<Builder> {
        private String flourType;
        private double weight;

        public Builder flourType(String flourType) {
            this.flourType = flourType;
            return this;
        }

        public Builder weight(double weight) {
            this.weight = weight;
            return this;
        }

        @Override
        protected Builder self() {
            return this;
        }

        @Override
        public Bread build() {
            return new Bread(this);
        }
    }

    public String getFlourType() {
        return flourType;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;

        Bread bread = (Bread) obj;
        return Double.compare(bread.weight, weight) == 0 &&
                Objects.equals(flourType, bread.flourType);
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + (flourType != null ? flourType.hashCode() : 0);
        long weightBits = Double.doubleToLongBits(weight);
        result = 31 * result + (int)(weightBits ^ (weightBits >>> 32));
        return result;
    }

    @Override
    public String toString() {
        return "Bread{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", price=" + getPrice() +
                ", flourType='" + flourType + '\'' +
                ", weight=" + weight +
                ", state=" + getState() +
                ", productionDate=" + getProductionDate() +
                '}';
    }
}