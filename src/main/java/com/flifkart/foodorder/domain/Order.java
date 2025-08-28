package com.flifkart.foodorder.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class Order {
    private static final AtomicLong ID_GEN = new AtomicLong(1);
    private final long id = ID_GEN.getAndIncrement();
    private final String user;
    private final List<OrderItem> items;
    private BigDecimal total;
    private OrderStatus status;
    private String assignedRestaurant; // name

    public Order(String user, List<OrderItem> items) {
        this.user = user;
        this.items = items;
        this.status = OrderStatus.REJECTED;
        this.total = BigDecimal.ZERO;
    }

    public long getId() { return id; }
    public String getUser() { return user; }
    public List<OrderItem> getItems() { return items; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public String getAssignedRestaurant() { return assignedRestaurant; }
    public void setAssignedRestaurant(String assignedRestaurant) { this.assignedRestaurant = assignedRestaurant; }
}
