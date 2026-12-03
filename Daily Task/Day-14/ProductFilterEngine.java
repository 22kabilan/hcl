import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ProductFilterEngine {

    private static final double GST_RATE = 0.18;

    static Predicate<Product> priceAtMost(double maxPrice) {
        return p -> p.price() <= maxPrice;
    }

    static Predicate<Product> priceAtLeast(double minPrice) {
        return p -> p.price() >= minPrice;
    }

    static Predicate<Product> inCategory(String category) {
        return p -> p.category().equalsIgnoreCase(category);
    }

    static final Predicate<Product> IN_STOCK = Product::inStock;

    static double addGst(double price) {
        return price * (1 + GST_RATE);
    }

    static String formatRupees(double amount) {
        return String.format("Rs.%,.2f", amount);
    }

    static String describe(Product product) {
        return String.format("%-14s %-12s %-14s %s",
                product.name(), product.category(), formatRupees(product.price()),
                product.inStock() ? "In stock" : "Out of stock");
    }

    static List<Product> defaultCatalog() {
        return List.of(
                new Product("Laptop", "Electronics", 55000, true),
                new Product("Smartphone", "Electronics", 18000, true),
                new Product("Headphones", "Electronics", 2500, false),
                new Product("Keyboard", "Electronics", 1200, true),
                new Product("Novel", "Books", 350, true),
                new Product("Textbook", "Books", 900, false),
                new Product("T-Shirt", "Clothing", 799, true),
                new Product("Jeans", "Clothing", 1999, true),
                new Product("Rice 10kg", "Grocery", 650, true),
                new Product("Olive Oil", "Grocery", 780, false));
    }

    public static void main(String[] args) {
        Supplier<List<Product>> catalogSupplier = ProductFilterEngine::defaultCatalog;
        Supplier<List<Product>> emptyResult = ArrayList::new;
        Supplier<Product> defaultProduct = Product::placeholder;
        Consumer<String> printer = System.out::println;

        List<Product> catalog = catalogSupplier.get();

        System.out.println("=== Full catalog (" + catalog.size() + " products) ===");
        catalog.stream().map(ProductFilterEngine::describe).forEach(printer);

        Predicate<Product> affordableElectronicsInStock =
                priceAtMost(20000).and(inCategory("Electronics")).and(IN_STOCK);
        runFilter("Electronics, price <= 20000, in stock", catalog, affordableElectronicsInStock, printer);

        Predicate<Product> booksOrClothing = inCategory("Books").or(inCategory("Clothing"));
        runFilter("Books OR Clothing", catalog, booksOrClothing, printer);

        runFilter("Out of stock (negate)", catalog, IN_STOCK.negate(), printer);

        runFilter("Out of stock (Predicate.not)", catalog, Predicate.not(Product::inStock), printer);

        Predicate<Product> midRangeInStock = priceAtLeast(500).and(priceAtMost(2000)).and(IN_STOCK);
        runFilter("Price 500-2000 and in stock", catalog, midRangeInStock, printer);

        Function<Product, String> displayName = Product::name;
        Function<Product, String> shout = displayName.andThen(String::toUpperCase);
        Function<Product, String> priceWithGst = ((Function<Product, Double>) Product::price)
                .andThen(ProductFilterEngine::addGst)
                .andThen(ProductFilterEngine::formatRupees);

        System.out.println("\n=== Function chains ===");
        System.out.println("name -> upper case:");
        catalog.stream().filter(IN_STOCK).map(shout).forEach(printer);
        System.out.println("price -> add 18% GST -> format:");
        catalog.stream().filter(inCategory("Books")).map(priceWithGst).forEach(printer);

        System.out.println("\n=== Supplier defaults ===");
        List<Product> noMatches = catalog.stream()
                .filter(inCategory("Toys"))
                .toList();
        List<Product> results = noMatches.isEmpty() ? emptyResult.get() : noMatches;
        System.out.println("Toys found: " + results.size());
        if (results.isEmpty()) {
            printer.accept("Fallback product -> " + describe(defaultProduct.get()));
        }
        System.out.println("Empty list from Supplier<List<Product>> : " + emptyResult.get());
    }

    private static void runFilter(String title, List<Product> catalog,
                                  Predicate<Product> filter, Consumer<String> printer) {
        System.out.println("\n=== " + title + " ===");
        List<String> lines = catalog.stream()
                .filter(filter)
                .map(ProductFilterEngine::describe)
                .toList();
        if (lines.isEmpty()) {
            printer.accept("(no products match)");
        } else {
            lines.forEach(printer);
        }
    }
}
