/* Amounts are in paise to avoid floating-point money errors. */
interface DiscountStrategy {
    long apply(long amount);
}

class NoDiscount implements DiscountStrategy {
    public long apply(long amount) { return amount; }
}

class PercentageDiscount implements DiscountStrategy {
    private final int percent;
    PercentageDiscount(int percent) {
        if (percent < 0 || percent > 100) throw new IllegalArgumentException("percent must be 0-100");
        this.percent = percent;
    }
    public long apply(long amount) { return amount - amount * percent / 100; }
}

class FlatDiscount implements DiscountStrategy {
    private final long off;
    FlatDiscount(long off) { this.off = off; }
    public long apply(long amount) { return Math.max(0, amount - off); }
}

class CheckoutService {
    private final DiscountStrategy discount;
    CheckoutService(DiscountStrategy discount) { this.discount = discount; }
    long total(long amount) { return discount.apply(amount); }
}
