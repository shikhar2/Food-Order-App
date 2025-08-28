package com.flifkart.foodorder.domain;

import java.math.BigDecimal;

public class OrderItem {
    private final String name;
    private final int quantity;
    private final BigDecimal unitPrice;

    public OrderItem(String name, int quantity, BigDecimal unitPrice) {
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
}
