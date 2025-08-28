package com.flifkart.foodorder.dto;

import java.util.Map;

public class OrderRequest {
    private final String user;
    private final Map<String, Integer> items; // itemName -> quantity
    private final SelectionStrategyType strategy;

    public OrderRequest(String user, Map<String, Integer> items, SelectionStrategyType strategy) {
        this.user = user;
        this.items = items;
        this.strategy = strategy;
    }

    public String getUser() { return user; }
    public Map<String, Integer> getItems() { return items; }
    public SelectionStrategyType getStrategy() { return strategy; }
}
