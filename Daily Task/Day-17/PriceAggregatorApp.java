import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.function.Supplier;

public class PriceAggregatorApp {

    private static final String PRODUCT = "Wireless Headphones";

    private static List<PriceSupplier> suppliers(boolean middleFails) {
        return List.of(
                new SimulatedSupplier("FastMart", 499.00, 1000, false),
                new SimulatedSupplier("ValueStore", 479.50, 1500, middleFails),
                new SimulatedSupplier("MegaDeals", 505.25, 2000, false));
    }

    private static long timed(String label, Supplier<List<Quote>> action, Map<String, Long> results) {
        System.out.println("--- " + label + " ---");
        long start = System.nanoTime();
        List<Quote> quotes = action.get();
        long millis = (System.nanoTime() - start) / 1_000_000;
        quotes.forEach(q -> System.out.println("  " + q));
        Optional<Quote> best = quotes.stream()
                .filter(Quote::isSuccess)
                .min((a, b) -> Double.compare(a.price(), b.price()));
        System.out.println("  Best price: " + best.map(q -> String.format("%s at Rs.%.2f", q.supplier(), q.price())).orElse("none"));
        System.out.println("  Time taken: " + millis + " ms");
        results.put(label, millis);
        return millis;
    }

    public static void main(String[] args) {
        Map<String, Long> scenarioA = new LinkedHashMap<>();
        Map<String, Long> scenarioB = new LinkedHashMap<>();

        System.out.println("Product: " + PRODUCT);
        System.out.println("Supplier delays: FastMart 1.0 s, ValueStore 1.5 s, MegaDeals 2.0 s");

        System.out.println("\n===== Scenario A: all suppliers respond =====");
        PriceAggregator allWork = new PriceAggregator(suppliers(false));
        timed("1. Sequential", () -> allWork.fetchSequentially(PRODUCT), scenarioA);
        timed("2. ExecutorService + Callable", () -> {
            try {
                return allWork.fetchWithExecutor(PRODUCT);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }, scenarioA);
        timed("3. CompletableFuture.allOf", () -> allWork.fetchWithCompletableFuture(PRODUCT), scenarioA);

        System.out.println("\n===== Scenario B: ValueStore fails =====");
        PriceAggregator oneFails = new PriceAggregator(suppliers(true));
        timed("1. Sequential", () -> oneFails.fetchSequentially(PRODUCT), scenarioB);
        timed("2. ExecutorService + Callable", () -> {
            try {
                return oneFails.fetchWithExecutor(PRODUCT);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }, scenarioB);
        timed("3. CompletableFuture.allOf + exceptionally", () -> oneFails.fetchWithCompletableFuture(PRODUCT), scenarioB);

        System.out.println("\n===== Timing summary (ms) =====");
        System.out.printf("%-45s %8s %8s%n", "Approach", "All OK", "One fails");
        List<String> approachesA = List.copyOf(scenarioA.keySet());
        List<String> approachesB = List.copyOf(scenarioB.keySet());
        for (int i = 0; i < approachesA.size(); i++) {
            System.out.printf("%-45s %8d %8d%n", approachesB.get(i),
                    scenarioA.get(approachesA.get(i)), scenarioB.get(approachesB.get(i)));
        }
    }
}
