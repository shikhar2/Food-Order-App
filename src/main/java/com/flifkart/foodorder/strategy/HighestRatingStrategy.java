package com.flifkart.foodorder.strategy;

import com.flifkart.foodorder.domain.Order;
import com.flifkart.foodorder.domain.Restaurant;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Component("HIGHEST_RATING")
public class HighestRatingStrategy implements SelectionStrategy {
    @Override
    public Optional<Restaurant> chooseRestaurant(Order order, List<Restaurant> candidates) {
        return candidates.stream()
                .max(Comparator.comparingDouble(Restaurant::getRating));
    }
}
