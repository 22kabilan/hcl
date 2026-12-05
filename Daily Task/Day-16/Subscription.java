import java.time.LocalDate;

public record Subscription(String id, Customer customer, String plan,
                           LocalDate startDate, int durationMonths, int graceDays) {
}
