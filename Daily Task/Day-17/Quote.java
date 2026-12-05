public record Quote(String supplier, double price, String error) {

    public static Quote ok(String supplier, double price) {
        return new Quote(supplier, price, null);
    }

    public static Quote failed(String supplier, String error) {
        return new Quote(supplier, Double.NaN, error);
    }

    public boolean isSuccess() {
        return error == null;
    }

    @Override
    public String toString() {
        if (isSuccess()) {
            return String.format("%-12s Rs.%.2f", supplier, price);
        }
        return String.format("%-12s FAILED (%s)", supplier, error);
    }
}
