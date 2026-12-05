import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SubscriptionService {

    private final Map<String, Subscription> store = new HashMap<>();

    public void add(Subscription subscription) {
        store.put(subscription.id(), subscription);
    }

    public Optional<Subscription> findById(String id) {
        return Optional.ofNullable(id).map(store::get);
    }

    public Optional<Customer> findCustomer(String id) {
        return findById(id).map(Subscription::customer);
    }

    public Optional<String> findCustomerEmail(String id) {
        return findCustomer(id)
                .map(Customer::email)
                .filter(email -> !email.isBlank())
                .map(String::toLowerCase);
    }

    public String getPlanName(String id) {
        return findById(id).map(Subscription::plan).orElse("UNKNOWN");
    }

    public Subscription getById(String id) {
        return findById(id).orElseThrow(() -> SubscriptionNotFoundException.forId(id));
    }

    public String getCustomerEmailOrThrow(String id) {
        getById(id);
        return findCustomerEmail(id).orElseThrow(
                () -> new SubscriptionNotFoundException("No email on file for subscription " + id));
    }

    public long daysRemaining(String id, LocalDate today) {
        return SubscriptionCalculator.daysRemaining(getById(id), today);
    }
}
