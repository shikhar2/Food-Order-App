package com.flifkart.foodorder.service;

import com.flifkart.foodorder.domain.Order;
import com.flifkart.foodorder.dto.OrderRequest;

public interface OrderService {
    Order placeOrder(OrderRequest request);
    Order markOrderCompleted(long orderId, String restaurantName);
    Order getOrder(long orderId);
}
