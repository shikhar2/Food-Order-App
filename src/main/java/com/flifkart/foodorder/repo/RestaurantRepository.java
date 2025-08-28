package com.flifkart.foodorder.repo;

import com.flifkart.foodorder.domain.Restaurant;

import java.util.Collection;
import java.util.Optional;

public interface RestaurantRepository {
    void save(Restaurant r);
    Optional<Restaurant> findByName(String name);
    Collection<Restaurant> findAll();
}
