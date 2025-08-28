package com.flifkart.foodorder.service;

import com.flifkart.foodorder.domain.*;
import com.flifkart.foodorder.dto.OrderRequest;
import com.flifkart.foodorder.dto.SelectionStrategyType;
import com.flifkart.foodorder.repo.OrderRepository;
import com.flifkart.foodorder.repo.RestaurantRepository;
import com.flifkart.foodorder.strategy.SelectionStrategyFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    private final RestaurantRepository restaurantRepo;
    private final OrderRepository orderRepo;
    private final SelectionStrategyFactory strategyFactory;

    public OrderServiceImpl(RestaurantRepository restaurantRepo, OrderRepository orderRepo, SelectionStrategyFactory strategyFactory) {
        this.restaurantRepo = restaurantRepo;
        this.orderRepo = orderRepo;
        this.strategyFactory = strategyFactory;
    }

    @Override
    public Order placeOrder(OrderRequest req) {
        // Build Order with items matched from restaurant prices later
        List<OrderItem> items = req.getItems().entrySet().stream()
                .map(e -> new OrderItem(e.getKey(), e.getValue(), BigDecimal.ZERO))
                .collect(Collectors.toList());
        Order order = new Order(req.getUser(), items);

        // find candidate restaurants which contain all items
        List<Restaurant> candidates = restaurantRepo.findAll().stream()
                .filter(r -> r.getMenu().keySet().containsAll(req.getItems().keySet()))
                .filter(Restaurant::canAcceptMore)
                .collect(Collectors.toList());

        if (candidates.isEmpty()) {
            order.setStatus(OrderStatus.REJECTED);
            orderRepo.save(order);
            return order;
        }

        // compute price for each candidate and attach unit prices to OrderItems (we will compute total after selection)
        // For selection, we need an Order with items priced according to candidate — strategy implementations may query restaurant menus directly.
        // Use strategy to pick one candidate
        SelectionStrategyType st = req.getStrategy() != null ? req.getStrategy() : SelectionStrategyType.LOWEST_COST;
        com.flifkart.foodorder.strategy.SelectionStrategy strategy = strategyFactory.getStrategy(st);

        // For strategies that need item prices, they read restaurant.getMenu()
        Optional<Restaurant> chosenOpt = strategy.chooseRestaurant(order, candidates);
        if (chosenOpt.isEmpty()) {
            order.setStatus(OrderStatus.REJECTED);
            orderRepo.save(order);
            return order;
        }
        Restaurant chosen = chosenOpt.get();

        // Atomically acquire capacity slot
        boolean acquired = chosen.tryAcquireSlot();
        if (!acquired) {
            order.setStatus(OrderStatus.REJECTED);
            orderRepo.save(order);
            return order;
        }

        // Fill order item unit prices using chosen restaurant menu and compute total
        BigDecimal total = BigDecimal.ZERO;
        List<OrderItem> priced = new ArrayList<>();
        for (OrderItem oi : order.getItems()) {
            MenuItem mi = chosen.getMenu().get(oi.getName());
            OrderItem pricedOi = new OrderItem(oi.getName(), oi.getQuantity(), mi.getPrice());
            priced.add(pricedOi);
            total = total.add(mi.getPrice().multiply(BigDecimal.valueOf(oi.getQuantity())));
        }
        order.setTotal(total);
        order.setStatus(OrderStatus.ACCEPTED);
        order.setAssignedRestaurant(chosen.getName());
        // Save final order
        orderRepo.save(order);
        return order;
    }

    @Override
    public Order markOrderCompleted(long orderId, String restaurantName) {
        Optional<Order> opt = orderRepo.findById(orderId);
        if (opt.isEmpty()) throw new IllegalArgumentException("Order not found: " + orderId);
        Order order = opt.get();
        if (order.getStatus() != OrderStatus.ACCEPTED) throw new IllegalStateException("Only ACCEPTED orders can be completed");
        if (!Objects.equals(order.getAssignedRestaurant(), restaurantName)) {
            throw new IllegalStateException("Only assigned restaurant can mark COMPLETED");
        }
        // mark completed and free slot
        order.setStatus(OrderStatus.COMPLETED);
        Optional<Restaurant> rOpt = restaurantRepo.findByName(restaurantName);
        rOpt.ifPresent(Restaurant::releaseSlot);
        orderRepo.save(order);
        return order;
    }


    @Override
    public Order getOrder(long orderId) {
        return orderRepo.findById(orderId).orElseThrow();
    }
}
