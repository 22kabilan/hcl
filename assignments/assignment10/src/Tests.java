import java.util.ArrayList;
import java.util.List;

public class Tests {
    public static void main(String[] args) {
        List<String> sent = new ArrayList<>();
        UserRepository repo = new InMemoryUserRepository();
        // Injection lets a test replace the real sender with a fake.
        RegistrationService s = new RegistrationService(new UserValidator(), repo, (to, m) -> sent.add(to));
        s.register("a@example.com");
        check("registration saves and notifies", repo.exists("a@example.com") && sent.size() == 1);
        check("invalid email rejected", fails(() -> s.register("bad")));
        check("duplicate rejected", fails(() -> s.register("a@example.com")));
        check("no mail on rejection", sent.size() == 1);
        check("10 percent discount", new PercentageDiscount(10).apply(100000) == 90000);
        check("flat discount never negative", new FlatDiscount(500).apply(100) == 0);
        check("unknown channel rejected", fails(() -> NotificationFactory.create("fax")));
    }
    static boolean fails(Runnable r) {
        try { r.run(); return false; } catch (RuntimeException e) { return true; }
    }
    static void check(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS " + name);
    }
}
