# Day 17 - Price Aggregator

Fetches a product price from 3 simulated slow suppliers in three ways and compares
the timings:
1. Sequentially
2. With ExecutorService and Callable
3. With CompletableFuture.allOf

One supplier failing is handled in each approach. In the CompletableFuture version
it is handled with exceptionally.

Files:
- PriceSupplier.java (interface)
- SimulatedSupplier.java (sleeps to simulate a slow call, can be set to fail)
- SupplierException.java
- Quote.java (record: supplier, price, error)
- PriceAggregator.java (the three approaches)
- PriceAggregatorApp.java (main class, runs both scenarios and prints timings)

## Suppliers
- FastMart: Rs.499.00, takes 1.0 s
- ValueStore: Rs.479.50, takes 1.5 s (this one fails in scenario B)
- MegaDeals: Rs.505.25, takes 2.0 s

## The three approaches
1. Sequential: a for loop calls each supplier one after another, so the total is
   the sum of the delays (1.0 + 1.5 + 2.0 = 4.5 s). A failure is caught with
   try/catch.
2. ExecutorService + Callable: each supplier call is a Callable submitted with
   invokeAll on a fixed thread pool. The calls run at the same time, so the total
   is about the slowest supplier (2.0 s). A failing Callable makes future.get()
   throw ExecutionException, which is caught per supplier.
3. CompletableFuture.allOf: each call runs with supplyAsync, followed by
   exceptionally, which turns an error into a failed Quote instead of breaking the
   whole result. allOf(...).join() waits for all of them. The total is again about
   2.0 s.

## Results (milliseconds)
    Approach                                 All OK   One fails
    1. Sequential                              4503        4502
    2. ExecutorService + Callable              2006        2001
    3. CompletableFuture.allOf + exceptionally 2009        2001

When ValueStore fails, the other two prices are still returned and the best price
becomes FastMart at Rs.499.00. Exact timings vary a little on each run.

## Comparison
- Parallel calls are about 2.2 times faster here, because the work is waiting
  (I/O-like) and the waits overlap.
- Both parallel versions take as long as the slowest supplier, not the sum.
- Callable + ExecutorService: simple and familiar, but errors arrive wrapped in
  ExecutionException and every future has to be checked.
- CompletableFuture: error handling is part of the chain (exceptionally), and
  allOf makes waiting for everything a single call.
- The CompletableFuture tasks use their own thread pool instead of the default
  common pool. The common pool has only as many threads as CPU cores minus one,
  so on a small machine blocking calls would queue up and lose the speed-up.
- Always call shutdown() on an ExecutorService you create, or the program may not
  exit.

How to run (JDK 17+). It takes about 15 seconds because of the simulated delays:

    javac *.java
    java PriceAggregatorApp
