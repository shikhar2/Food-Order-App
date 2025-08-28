package com.flifkart.foodorder.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class MenuItem {
    private final String name;
    private BigDecimal price;

    public MenuItem(String name, BigDecimal price) {
        this.name = Objects.requireNonNull(name);
        this.price = Objects.requireNonNull(price);
    }

    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
