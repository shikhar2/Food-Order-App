package com.flifkart.foodorder.domain;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Restaurant {
    private final String name;
    private double rating; // out of 5
    private final int maxNoOfOrders;
    private final AtomicInteger currentProcessingOrders = new AtomicInteger(0);

    // menu: itemName -> MenuItem
    private final Map<String, MenuItem> menu = new ConcurrentHashMap<>();

    public Restaurant(String name, double rating, int maxNoOfOrders) {
        this.name = name;
        this.rating = rating;
        this.maxNoOfOrders = maxNoOfOrders;
    }

    public String getName() { return name; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    public int getMaxNoOfOrders() { return maxNoOfOrders; }
    public AtomicInteger getCurrentProcessingOrders() { return currentProcessingOrders; }

    public Map<String, MenuItem> getMenu() { return menu; }

    public boolean canAcceptMore() {
        return currentProcessingOrders.get() < maxNoOfOrders;
    }

    /**
     * Atomically try to increment processing count if below capacity.
     * @return true if successfully incremented, false otherwise
     */
    public boolean tryAcquireSlot() {
        while (true) {
            int cur = currentProcessingOrders.get();
            if (cur >= maxNoOfOrders) return false;
            if (currentProcessingOrders.compareAndSet(cur, cur + 1)) return true;
        }
    }

    public void releaseSlot() {
        currentProcessingOrders.updateAndGet(v -> Math.max(0, v - 1));
    }
}
