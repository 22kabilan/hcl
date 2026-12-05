public interface PriceSupplier {

    String name();

    double fetchPrice(String product) throws Exception;
}
