package com.flifkart.foodorder.strategy;

import com.flifkart.foodorder.domain.Restaurant;
import com.flifkart.foodorder.domain.Order;

import java.util.List;
import java.util.Optional;

public interface SelectionStrategy {
    /**
     * Choose a restaurant from candidates for the order.
     */
    Optional<Restaurant> chooseRestaurant(Order order, List<Restaurant> candidates);
}
