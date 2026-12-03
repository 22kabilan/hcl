import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

public class SalesAnalytics {

    private static final String[] CATEGORIES = {"Electronics", "Books", "Clothing", "Grocery", "Furniture"};
    private static final String[][] PRODUCTS = {
            {"Laptop", "Smartphone", "Headphones", "Keyboard"},
            {"Novel", "Textbook", "Comic", "Dictionary"},
            {"T-Shirt", "Jeans", "Jacket", "Socks"},
            {"Rice", "Olive Oil", "Tea", "Coffee"},
            {"Desk", "Chair", "Bookshelf", "Lamp"}
    };
    private static final double[][] PRICES = {
            {55000, 18000, 2500, 1200},
            {350, 900, 250, 600},
            {799, 1999, 3499, 199},
            {650, 780, 320, 450},
            {8500, 4500, 6200, 900}
    };

    static List<Order> generateOrders(int count, long seed) {
        Random random = new Random(seed);
        Order.Status[] statuses = Order.Status.values();
        List<Order> orders = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            int categoryIndex = random.nextInt(CATEGORIES.length);
            int productIndex = random.nextInt(PRODUCTS[categoryIndex].length);
            orders.add(new Order(
                    i,
                    String.format("Customer-%02d", 1 + random.nextInt(40)),
                    CATEGORIES[categoryIndex],
                    PRODUCTS[categoryIndex][productIndex],
                    statuses[random.nextInt(statuses.length)],
                    1 + random.nextInt(5),
                    PRICES[categoryIndex][productIndex]));
        }
        return orders;
    }

    static double heavyScore(Order order) {
        double score = order.total();
        for (int i = 1; i <= 50_000; i++) {
            score += Math.sin(score + i) * Math.sqrt(i);
        }
        return score;
    }

    public static void main(String[] args) {
        List<Order> orders = generateOrders(1000, 42L);
        System.out.println("Orders generated: " + orders.size());

        System.out.println("\n=== 1. Revenue by category (groupingBy + summingDouble) ===");
        Map<String, Double> revenueByCategory = orders.stream()
                .collect(Collectors.groupingBy(Order::category, Collectors.summingDouble(Order::total)));
        revenueByCategory.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> System.out.printf("%-12s Rs.%,15.2f%n", e.getKey(), e.getValue()));

        System.out.println("\n=== 2. Top 3 customers by revenue ===");
        orders.stream()
                .collect(Collectors.groupingBy(Order::customer, Collectors.summingDouble(Order::total)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .forEach(e -> System.out.printf("%-12s Rs.%,15.2f%n", e.getKey(), e.getValue()));

        System.out.println("\n=== 3. Orders partitioned by status (delivered vs not delivered) ===");
        Map<Boolean, List<Order>> partitioned = orders.stream()
                .collect(Collectors.partitioningBy(o -> o.status() == Order.Status.DELIVERED));
        System.out.println("Delivered     : " + partitioned.get(true).size() + " orders");
        System.out.println("Not delivered : " + partitioned.get(false).size() + " orders");
        System.out.println("Count per status:");
        orders.stream()
                .collect(Collectors.groupingBy(Order::status, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.printf("  %-10s %d%n", e.getKey(), e.getValue()));

        System.out.println("\n=== 4. Average basket size ===");
        double averageItems = orders.stream().mapToInt(Order::quantity).average().orElse(0);
        double averageValue = orders.stream().mapToDouble(Order::total).average().orElse(0);
        System.out.printf("Average items per order : %.2f%n", averageItems);
        System.out.printf("Average order value     : Rs.%,.2f%n", averageValue);

        System.out.println("\n=== 5. Comma-joined product list ===");
        String productList = orders.stream()
                .map(Order::product)
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));
        System.out.println(productList);

        System.out.println("\n=== 6. Sequential vs parallel (CPU-heavy map) ===");
        System.out.println("Available processors: " + Runtime.getRuntime().availableProcessors());
        orders.stream().limit(50).mapToDouble(SalesAnalytics::heavyScore).sum();

        long start = System.nanoTime();
        double sequentialSum = orders.stream().mapToDouble(SalesAnalytics::heavyScore).sum();
        long sequentialMs = (System.nanoTime() - start) / 1_000_000;

        start = System.nanoTime();
        double parallelSum = orders.parallelStream().mapToDouble(SalesAnalytics::heavyScore).sum();
        long parallelMs = (System.nanoTime() - start) / 1_000_000;

        System.out.println("Sequential : " + sequentialMs + " ms");
        System.out.println("Parallel   : " + parallelMs + " ms");
        System.out.printf("Speed-up   : %.2fx%n", (double) sequentialMs / Math.max(1, parallelMs));
        System.out.println("Results match (within rounding): "
                + (Math.abs(sequentialSum - parallelSum) < 1e-3 * Math.abs(sequentialSum)));
    }
}
