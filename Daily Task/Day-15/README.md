# Day 15 - Sales Analytics

## Task
From a list of 1,000 orders compute revenue by category (`groupingBy` + `summingDouble`), top 3 customers, orders partitioned by status, average basket size and a comma-joined product list. Time sequential vs parallel for a CPU-heavy map.

## Files
- `Order.java` - record `Order(id, customer, category, product, status, quantity, unitPrice)` with `total()` and a `Status` enum
- `SalesAnalytics.java` - generates 1,000 orders (fixed random seed 42, so results are repeatable) and runs every analysis

## Analyses
| # | Requirement | Collector / technique |
|---|-------------|-----------------------|
| 1 | Revenue by category | `groupingBy(Order::category, summingDouble(Order::total))`, sorted by revenue |
| 2 | Top 3 customers | `groupingBy(customer, summingDouble(total))`, sort entries by value descending, `limit(3)` |
| 3 | Orders partitioned by status | `partitioningBy(o -> o.status() == DELIVERED)`, plus `groupingBy(status, counting())` for a count per status |
| 4 | Average basket size | `mapToInt(Order::quantity).average()` (items per order) and `mapToDouble(Order::total).average()` (order value) |
| 5 | Comma-joined product list | `map(Order::product).distinct().sorted().collect(joining(", "))` |
| 6 | Sequential vs parallel | `stream()` vs `parallelStream()` on a CPU-heavy `mapToDouble`, timed with `System.nanoTime()` |

## Results (seed 42)
**Revenue by category**
| Category | Revenue |
|----------|---------|
| Electronics | Rs.12,486,300.00 |
| Furniture | Rs.3,179,300.00 |
| Clothing | Rs.900,452.00 |
| Grocery | Rs.369,130.00 |
| Books | Rs.299,450.00 |

**Top 3 customers:** Customer-18 (Rs.1,057,035.00), Customer-13 (Rs.994,372.00), Customer-20 (Rs.819,276.00)

**Partition:** 249 delivered, 751 not delivered (DELIVERED 249, SHIPPED 243, PENDING 252, CANCELLED 256)

**Average basket:** 3.02 items per order, Rs.17,234.63 per order

**Products:** Bookshelf, Chair, Coffee, Comic, Desk, Dictionary, Headphones, Jacket, Jeans, Keyboard, Lamp, Laptop, Novel, Olive Oil, Rice, Smartphone, Socks, T-Shirt, Tea, Textbook

## Sequential vs parallel timing
The CPU-heavy map runs 50,000 iterations of `Math.sin` / `Math.sqrt` per order (1,000 orders). A short warm-up runs first so JIT compilation does not skew the first measurement.

| Machine | Processors | Sequential | Parallel | Speed-up |
|---------|------------|------------|----------|----------|
| Test environment used while writing this | 1 | 1,560 ms | 1,566 ms | 1.00x |
| My computer (fill in after running) | ? | ? ms | ? ms | ?x |

**Why this matters:** parallel streams split the work across the common ForkJoin pool, one worker per CPU core. With 1 core there is nothing to run in parallel, so there is no gain. On a machine with N cores a CPU-heavy map typically speeds up by close to N times. Parallel streams are only worth using when the work per element is large (as here), the data source splits well (lists/arrays), and the operations have no shared mutable state. For tiny per-element work, the splitting overhead makes parallel slower.

## Run (JDK 17+)
```bash
javac *.java
java SalesAnalytics
```
