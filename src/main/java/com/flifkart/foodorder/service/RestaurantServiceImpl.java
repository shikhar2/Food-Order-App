package com.flifkart.foodorder.service;

import com.flifkart.foodorder.domain.MenuItem;
import com.flifkart.foodorder.domain.Restaurant;
import com.flifkart.foodorder.repo.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;

@Service
public class RestaurantServiceImpl implements RestaurantService {
    private final RestaurantRepository restaurantRepo;

    public RestaurantServiceImpl(RestaurantRepository restaurantRepo) {
        this.restaurantRepo = restaurantRepo;
    }

    @Override
    public Restaurant onboard(String name, double rating, int maxNoOfOrders, Map<String, BigDecimal> menu) {
        Restaurant r = new Restaurant(name, rating, maxNoOfOrders);
        if (menu != null) {
            menu.forEach((k, v) -> r.getMenu().put(k, new MenuItem(k, v)));
        }
        restaurantRepo.save(r);
        return r;
    }

    @Override
    public void addOrUpdateMenuItem(String restaurantName, String itemName, BigDecimal price) {
        var opt = restaurantRepo.findByName(restaurantName);
        if (opt.isEmpty()) throw new IllegalArgumentException("Restaurant not found: " + restaurantName);
        Restaurant r = opt.get();
        r.getMenu().compute(itemName, (k, old) -> new MenuItem(k, price));
        restaurantRepo.save(r);
    }

    @Override
    public Collection<Restaurant> listAll() {
        return restaurantRepo.findAll();
    }
}
