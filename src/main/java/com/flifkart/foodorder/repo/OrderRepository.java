package com.flifkart.foodorder.repo;

import com.flifkart.foodorder.domain.Order;

import java.util.Optional;

public interface OrderRepository {
    void save(Order order);
    Optional<Order> findById(long id);
}
