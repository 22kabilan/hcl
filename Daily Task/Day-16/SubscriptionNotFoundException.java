public class SubscriptionNotFoundException extends RuntimeException {

    public SubscriptionNotFoundException(String message) {
        super(message);
    }

    public static SubscriptionNotFoundException forId(String id) {
        return new SubscriptionNotFoundException("Subscription not found: " + id);
    }
}
