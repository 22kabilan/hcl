import java.util.HashMap;
import java.util.Map;

public class LegacySubscriptionService {

    private final Map<String, Subscription> store = new HashMap<>();

    public void add(Subscription subscription) {
        store.put(subscription.id(), subscription);
    }

    public Subscription findById(String id) {
        if (id == null) {
            return null;
        }
        return store.get(id);
    }

    public Customer findCustomer(String id) {
        Subscription subscription = findById(id);
        if (subscription == null) {
            return null;
        }
        return subscription.customer();
    }

    public String getCustomerEmail(String id) {
        Customer customer = findCustomer(id);
        if (customer == null) {
            return null;
        }
        String email = customer.email();
        if (email == null || email.isBlank()) {
            return null;
        }
        return email.toLowerCase();
    }

    public String getPlanName(String id) {
        Subscription subscription = findById(id);
        if (subscription != null && subscription.plan() != null) {
            return subscription.plan();
        }
        return "UNKNOWN";
    }
}
