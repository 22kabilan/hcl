import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SubscriptionDemo {

    private static final DateTimeFormatter DATE_TIME =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z (xxx)");

    public static void main(String[] args) {
        Clock clock = Clock.fixed(Instant.parse("2026-12-05T10:00:00Z"), SubscriptionCalculator.UTC);
        Instant now = clock.instant();
        LocalDate todayIst = SubscriptionCalculator.todayIn(SubscriptionCalculator.IST, now);

        List<Subscription> subscriptions = List.of(
                new Subscription("S1", new Customer("Arun", "Arun@Example.com"), "PREMIUM",
                        LocalDate.of(2026, 6, 15), 12, 7),
                new Subscription("S2", new Customer("Bhavani", "bhavani@example.com"), "BASIC",
                        LocalDate.of(2025, 12, 1), 12, 10),
                new Subscription("S3", new Customer("Charan", null), "BASIC",
                        LocalDate.of(2026, 1, 31), 1, 5),
                new Subscription("S4", new Customer("Divya", "divya@example.com"), "STANDARD",
                        LocalDate.of(2026, 10, 30), 2, 3));

        System.out.println("Fixed current time : " + now + " (UTC)");
        System.out.println("Today in IST       : " + todayIst);

        System.out.println("\n=== 1. Expiry, days remaining, grace period ===");
        System.out.printf("%-4s %-9s %-11s %-11s %-11s %-6s %-6s %s%n",
                "ID", "Customer", "Start", "Expiry", "Grace ends", "Days", "Grace", "Status");
        for (Subscription s : subscriptions) {
            System.out.printf("%-4s %-9s %-11s %-11s %-11s %-6d %-6d %s%n",
                    s.id(), s.customer().name(), s.startDate(),
                    SubscriptionCalculator.expiryDate(s),
                    SubscriptionCalculator.graceEndDate(s),
                    SubscriptionCalculator.daysRemaining(s, todayIst),
                    SubscriptionCalculator.graceDaysRemaining(s, todayIst),
                    SubscriptionCalculator.status(s, todayIst));
        }
        System.out.println("Note: S3 starts on 31 Jan, and plusMonths(1) gives 28 Feb (the last valid day), not an error.");

        System.out.println("\n=== 2. IST / UTC conversions ===");
        Subscription s4 = subscriptions.get(3);
        ZonedDateTime deadlineIst = SubscriptionCalculator.expiryDeadlineIst(s4);
        ZonedDateTime deadlineUtc = SubscriptionCalculator.toUtc(deadlineIst);
        System.out.println("S4 expiry deadline (IST) : " + deadlineIst.format(DATE_TIME));
        System.out.println("S4 expiry deadline (UTC) : " + deadlineUtc.format(DATE_TIME));
        System.out.println("Back to IST              : " + SubscriptionCalculator.toIst(deadlineUtc).format(DATE_TIME));
        Duration left = SubscriptionCalculator.timeUntilExpiry(s4, now);
        System.out.println("Time until S4 expires    : " + SubscriptionCalculator.formatDuration(left));

        ZonedDateTime purchaseUtc = ZonedDateTime.parse("2026-10-30T22:00:00Z");
        ZonedDateTime purchaseIst = SubscriptionCalculator.toIst(purchaseUtc);
        System.out.println("\nPurchase time (UTC) : " + purchaseUtc.format(DATE_TIME));
        System.out.println("Purchase time (IST) : " + purchaseIst.format(DATE_TIME));
        System.out.println("The date differs: " + purchaseUtc.toLocalDate() + " in UTC but "
                + purchaseIst.toLocalDate() + " in IST.");

        System.out.println("\n=== 3. Same instant, different 'today' ===");
        Instant lateEvening = Instant.parse("2026-12-05T20:30:00Z");
        LocalDate todayUtc2 = SubscriptionCalculator.todayIn(SubscriptionCalculator.UTC, lateEvening);
        LocalDate todayIst2 = SubscriptionCalculator.todayIn(SubscriptionCalculator.IST, lateEvening);
        System.out.println("Instant " + lateEvening);
        System.out.println("Today in UTC: " + todayUtc2 + " -> S4 days remaining: "
                + SubscriptionCalculator.daysRemaining(s4, todayUtc2));
        System.out.println("Today in IST: " + todayIst2 + " -> S4 days remaining: "
                + SubscriptionCalculator.daysRemaining(s4, todayIst2));

        System.out.println("\n=== 4. Null-heavy service (before) ===");
        LegacySubscriptionService legacy = new LegacySubscriptionService();
        subscriptions.forEach(legacy::add);
        System.out.println("findById(\"S9\")          : " + legacy.findById("S9"));
        System.out.println("getCustomerEmail(\"S9\")  : " + legacy.getCustomerEmail("S9"));
        System.out.println("getCustomerEmail(\"S3\")  : " + legacy.getCustomerEmail("S3"));
        try {
            System.out.println(legacy.getCustomerEmail("S3").length());
        } catch (NullPointerException e) {
            System.out.println("Caller forgot a null check -> NullPointerException");
        }

        System.out.println("\n=== 5. Optional service (after) ===");
        SubscriptionService service = new SubscriptionService();
        subscriptions.forEach(service::add);
        System.out.println("findById(\"S9\")              : " + service.findById("S9"));
        System.out.println("findCustomerEmail(\"S1\")     : " + service.findCustomerEmail("S1"));
        System.out.println("findCustomerEmail(\"S3\")     : " + service.findCustomerEmail("S3"));
        System.out.println("getPlanName(\"S9\")           : " + service.getPlanName("S9"));
        System.out.println("getPlanName(\"S2\")           : " + service.getPlanName("S2"));
        System.out.println("findCustomerEmail(\"S1\") with ifPresentOrElse:");
        service.findCustomerEmail("S1").ifPresentOrElse(
                email -> System.out.println("  send reminder to " + email),
                () -> System.out.println("  no email, skip reminder"));

        System.out.println("\n=== 6. orElseThrow with a custom exception ===");
        System.out.println("daysRemaining(\"S1\") : " + service.daysRemaining("S1", todayIst));
        try {
            service.getById("S9");
        } catch (SubscriptionNotFoundException e) {
            System.out.println("getById(\"S9\")                 -> " + e.getMessage());
        }
        try {
            service.getCustomerEmailOrThrow("S3");
        } catch (SubscriptionNotFoundException e) {
            System.out.println("getCustomerEmailOrThrow(\"S3\") -> " + e.getMessage());
        }
        try {
            service.daysRemaining(null, todayIst);
        } catch (SubscriptionNotFoundException e) {
            System.out.println("daysRemaining(null)           -> " + e.getMessage());
        }
    }
}
