public record Order(int id, String customer, String category, String product,
                    Status status, int quantity, double unitPrice) {

    public enum Status {
        DELIVERED, SHIPPED, PENDING, CANCELLED
    }

    public double total() {
        return quantity * unitPrice;
    }
}
