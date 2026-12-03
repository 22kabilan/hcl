public record Product(String name, String category, double price, boolean inStock) {

    public static Product placeholder() {
        return new Product("Unnamed Product", "General", 0.0, false);
    }
}
