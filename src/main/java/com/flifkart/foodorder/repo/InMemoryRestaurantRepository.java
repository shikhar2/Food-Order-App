package com.flifkart.foodorder.repo;

import com.flifkart.foodorder.domain.Restaurant;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryRestaurantRepository implements RestaurantRepository {
    private final Map<String, Restaurant> map = new ConcurrentHashMap<>();

    @Override
    public void save(Restaurant r) { map.put(r.getName(), r); }

    @Override
    public Optional<Restaurant> findByName(String name) {
        return Optional.ofNullable(map.get(name));
    }

    @Override
    public Collection<Restaurant> findAll() {
        return map.values();
    }
}
