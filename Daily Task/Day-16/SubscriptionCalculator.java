import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class SubscriptionCalculator {

    public static final ZoneId IST = ZoneId.of("Asia/Kolkata");
    public static final ZoneId UTC = ZoneId.of("UTC");

    private SubscriptionCalculator() {
    }

    public static LocalDate expiryDate(Subscription subscription) {
        return subscription.startDate().plusMonths(subscription.durationMonths());
    }

    public static LocalDate graceEndDate(Subscription subscription) {
        return expiryDate(subscription).plusDays(subscription.graceDays());
    }

    public static long daysRemaining(Subscription subscription, LocalDate today) {
        return Math.max(0, ChronoUnit.DAYS.between(today, expiryDate(subscription)));
    }

    public static long graceDaysRemaining(Subscription subscription, LocalDate today) {
        if (!today.isAfter(expiryDate(subscription))) {
            return subscription.graceDays();
        }
        return Math.max(0, ChronoUnit.DAYS.between(today, graceEndDate(subscription)));
    }

    public static SubscriptionStatus status(Subscription subscription, LocalDate today) {
        if (!today.isAfter(expiryDate(subscription))) {
            return SubscriptionStatus.ACTIVE;
        }
        if (!today.isAfter(graceEndDate(subscription))) {
            return SubscriptionStatus.IN_GRACE;
        }
        return SubscriptionStatus.EXPIRED;
    }

    public static ZonedDateTime expiryDeadlineIst(Subscription subscription) {
        return expiryDate(subscription).atTime(23, 59, 59).atZone(IST);
    }

    public static ZonedDateTime toUtc(ZonedDateTime dateTime) {
        return dateTime.withZoneSameInstant(UTC);
    }

    public static ZonedDateTime toIst(ZonedDateTime dateTime) {
        return dateTime.withZoneSameInstant(IST);
    }

    public static LocalDate todayIn(ZoneId zone, Instant now) {
        return now.atZone(zone).toLocalDate();
    }

    public static Duration timeUntilExpiry(Subscription subscription, Instant now) {
        Duration duration = Duration.between(now, expiryDeadlineIst(subscription).toInstant());
        return duration.isNegative() ? Duration.ZERO : duration;
    }

    public static String formatDuration(Duration duration) {
        long days = duration.toDays();
        long hours = duration.toHoursPart();
        long minutes = duration.toMinutesPart();
        return days + " days " + hours + " hours " + minutes + " minutes";
    }
}
