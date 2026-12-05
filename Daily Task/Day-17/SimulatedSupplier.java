public class SimulatedSupplier implements PriceSupplier {

    private final String name;
    private final double price;
    private final long delayMillis;
    private final boolean failing;

    public SimulatedSupplier(String name, double price, long delayMillis, boolean failing) {
        this.name = name;
        this.price = price;
        this.delayMillis = delayMillis;
        this.failing = failing;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public double fetchPrice(String product) throws Exception {
        Thread.sleep(delayMillis);
        if (failing) {
            throw new SupplierException(name + " is unavailable");
        }
        return price;
    }
}
