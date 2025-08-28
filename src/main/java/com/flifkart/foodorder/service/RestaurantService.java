package com.flifkart.foodorder.service;

import com.flifkart.foodorder.domain.Restaurant;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;

public interface RestaurantService {
    Restaurant onboard(String name, double rating, int maxNoOfOrders, Map<String, BigDecimal> menu);
    void addOrUpdateMenuItem(String restaurantName, String itemName, BigDecimal price);
    Collection<Restaurant> listAll();
}
