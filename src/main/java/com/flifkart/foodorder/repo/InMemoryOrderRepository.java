package com.flifkart.foodorder.repo;

import com.flifkart.foodorder.domain.Order;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryOrderRepository implements OrderRepository {
    private final Map<Long, Order> map = new ConcurrentHashMap<>();

    @Override
    public void save(Order order) { map.put(order.getId(), order); }

    @Override
    public Optional<Order> findById(long id) {
        return Optional.ofNullable(map.get(id));
    }
}
