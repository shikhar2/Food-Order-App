package com.flifkart.foodorder.strategy;

import com.flifkart.foodorder.domain.Order;
import com.flifkart.foodorder.domain.OrderItem;
import com.flifkart.foodorder.domain.Restaurant;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Component("LOWEST_COST")
public class LowestCostStrategy implements SelectionStrategy {
    @Override
    public Optional<Restaurant> chooseRestaurant(Order order, List<Restaurant> candidates) {
        return candidates.stream()
                .min(Comparator.comparing(r -> computeTotal(r, order)));
    }

    private BigDecimal computeTotal(Restaurant r, Order order) {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem oi : order.getItems()) {
            total = total.add(r.getMenu().get(oi.getName()).getPrice().multiply(BigDecimal.valueOf(oi.getQuantity())));
        }
        return total;
    }
}
