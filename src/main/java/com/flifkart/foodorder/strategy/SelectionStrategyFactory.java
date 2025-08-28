package com.flifkart.foodorder.strategy;

import com.flifkart.foodorder.dto.SelectionStrategyType;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class SelectionStrategyFactory {
    private final Map<String, SelectionStrategy> strategies;

    public SelectionStrategyFactory(Map<String, SelectionStrategy> strategies) {
        this.strategies = strategies;
    }

    public SelectionStrategy getStrategy(SelectionStrategyType type) {
        SelectionStrategy s = strategies.get(type.name());
        if (s == null) throw new IllegalArgumentException("Strategy not found: " + type);
        return s;
    }
}
