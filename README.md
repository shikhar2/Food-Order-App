# Thinkify Labs - Food Order (In-memory Spring Boot)

This is an in-memory Spring Boot project demonstrating the Food Ordering assignment requirements.
Run with: `mvn spring-boot:run`

* The application prints a demo sequence matching the sample test cases to the console.

* Functional correctness: show sample cases and logic behind each assignment (cost vs rating).

* Pluggable selection strategy: show strategy/ folder and SelectionStrategyFactory. Add a strategy quickly to demonstrate “pluggable”.

* Capacity enforcement: show maxNoOfOrders in Restaurant and explain tryAcquireSlot() preventing over-assignment.

* Separation of concerns: repo ⇢ service ⇢ strategy ⇢ runner — briefly explain each responsibility.

* Thread-safety: explain choice of ConcurrentHashMap and AtomicInteger.

* No DB: explain that requirements forced in-memory and why that simplifies demo; swapping to a DB is easy (replace repo implementations).

* Where to change inputs: DemoRunner.java — change menus, ratings, capacities, or orders and re-run instantly.