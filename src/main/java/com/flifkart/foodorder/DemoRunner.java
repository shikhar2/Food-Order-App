package com.flifkart.foodorder;

import com.flifkart.foodorder.domain.Order;
import com.flifkart.foodorder.dto.OrderRequest;
import com.flifkart.foodorder.dto.SelectionStrategyType;
import com.flifkart.foodorder.service.OrderService;
import com.flifkart.foodorder.service.RestaurantService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class DemoRunner implements CommandLineRunner {
    private final RestaurantService restaurantService;
    private final OrderService orderService;

    public DemoRunner(RestaurantService restaurantService, OrderService orderService) {
        this.restaurantService = restaurantService;
        this.orderService = orderService;
    }

    @Override
    public void run(String... args) {
        // Onboard R1, R2, R3
        Map<String, BigDecimal> r1menu = new LinkedHashMap<>();
        r1menu.put("Veg Biryani", BigDecimal.valueOf(100));
        r1menu.put("Chicken Biryani", BigDecimal.valueOf(150));
        restaurantService.onboard("R1", 4.5, 5, r1menu);

        Map<String, BigDecimal> r2menu = new LinkedHashMap<>();
        r2menu.put("Idli", BigDecimal.valueOf(10));
        r2menu.put("Dosa", BigDecimal.valueOf(50));
        r2menu.put("Veg Biryani", BigDecimal.valueOf(80));
        r2menu.put("Chicken Biryani", BigDecimal.valueOf(175));
        restaurantService.onboard("R2", 4.0, 5, r2menu);

        Map<String, BigDecimal> r3menu = new LinkedHashMap<>();
        r3menu.put("Idli", BigDecimal.valueOf(15));
        r3menu.put("Dosa", BigDecimal.valueOf(30));
        r3menu.put("Gobi Manchurian", BigDecimal.valueOf(150));
        r3menu.put("Chicken Biryani", BigDecimal.valueOf(175));
        restaurantService.onboard("R3", 4.9, 1, r3menu);

        System.out.println("=== After onboarding ===");
        restaurantService.listAll().forEach(r -> System.out.println("Restaurant: " + r.getName() + " rating=" + r.getRating()));

        // Update menus
        restaurantService.addOrUpdateMenuItem("R1", "Chicken65", BigDecimal.valueOf(250));
        restaurantService.addOrUpdateMenuItem("R2", "Chicken Biryani", BigDecimal.valueOf(150));
        System.out.println("=== After updates ===");

        // Place Order 01 (Ashwin): Idli:3 Dosa:1, Lowest Cost -> expected R3 (75 vs 80)
        Map<String, Integer> items1 = new LinkedHashMap<>();
        items1.put("Idli", 3);
        items1.put("Dosa", 1);
        Order o1 = orderService.placeOrder(new OrderRequest("Ashwin", items1, SelectionStrategyType.LOWEST_COST));
        System.out.println("Order 01 assigned to: " + o1.getAssignedRestaurant() + " (status=" + o1.getStatus() + ", total=" + o1.getTotal() + ")"); // expect R3

        // Place Order 02 (Harish): same items, Lowest Cost -> expected R2 since R3 capacity full
        Order o2 = orderService.placeOrder(new OrderRequest("Harish", items1, SelectionStrategyType.LOWEST_COST));
        System.out.println("Order 02 assigned to: " + o2.getAssignedRestaurant() + " (status=" + o2.getStatus() + ")"); // expect R2

        // Place Order 03 (Shruthi): Veg Biryani:3 Dosa:1, Highest Rating -> expected R1 (rating 4.5 > 4.0)
        Map<String, Integer> items3 = new LinkedHashMap<>();
        items3.put("Veg Biryani", 3);
        items3.put("Dosa", 1);
        Order o3 = orderService.placeOrder(new OrderRequest("Shruthi", items3, SelectionStrategyType.HIGHEST_RATING));
        System.out.println("Order 03 assigned to: " + o3.getAssignedRestaurant() + " (status=" + o3.getStatus() + ")"); // expect R1

        // R3 marks Order 01 as COMPLETED
        orderService.markOrderCompleted(o1.getId(), "R3");
        System.out.println("Order 01 marked COMPLETED by R3");

        // Place Order 04 (Harish): Idli:3 Dosa:1, Lowest Cost -> R3 available again
        Order o4 = orderService.placeOrder(new OrderRequest("Harish", items1, SelectionStrategyType.LOWEST_COST));
        System.out.println("Order 04 assigned to: " + o4.getAssignedRestaurant() + " (status=" + o4.getStatus() + ")"); // expect R3

        // Place Order 05 (Diya): Idli:3 Paneer Tikka:1 -> cannot assign (no restaurant with Paneer Tikka)
        Map<String, Integer> items5 = new LinkedHashMap<>();
        items5.put("Idli", 3);
        items5.put("Paneer Tikka", 1);
        Order o5 = orderService.placeOrder(new OrderRequest("Diya", items5, SelectionStrategyType.LOWEST_COST));
        System.out.println("Order 05 status: " + o5.getStatus() + (o5.getAssignedRestaurant() == null ? " (No assignment)" : " assigned to " + o5.getAssignedRestaurant()));
    }
}
