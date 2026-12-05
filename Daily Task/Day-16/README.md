# Day 16 - Subscription Calculator

Uses java.time to compute expiry dates, days remaining, grace periods and IST/UTC
conversions. Also refactors a null-heavy lookup service to use Optional and
orElseThrow with a custom exception.

Files:
- Customer.java, Subscription.java (records)
- SubscriptionStatus.java (ACTIVE, IN_GRACE, EXPIRED)
- SubscriptionCalculator.java (all the date and time calculations)
- SubscriptionNotFoundException.java (custom unchecked exception)
- LegacySubscriptionService.java (before: returns null everywhere)
- SubscriptionService.java (after: returns Optional)
- SubscriptionDemo.java (main class)

## Date calculations
- Expiry date = start date plus the duration in months (plusMonths).
  If the start is 31 Jan and the duration is 1 month, the result is 28 Feb
  because plusMonths moves to the last valid day of the month.
- Days remaining = ChronoUnit.DAYS.between(today, expiry), never below 0.
- Grace period end = expiry date plus the grace days.
- Status: ACTIVE up to and including the expiry date, IN_GRACE until the grace
  end date, EXPIRED after that.

## IST / UTC conversions
- IST is ZoneId "Asia/Kolkata" (UTC+05:30), UTC is ZoneId "UTC".
- The expiry deadline is the end of the expiry day in IST (23:59:59). In UTC the
  same moment is 18:29:59 of the same day.
- withZoneSameInstant converts between zones without changing the moment.
- The date can change when converting. A purchase at 22:00 UTC on 30 Oct is
  03:30 IST on 31 Oct.
- "Today" depends on the zone. At 20:30 UTC on 5 Dec it is already 6 Dec in IST,
  so days remaining is one day lower when calculated with the IST date.
- The demo uses a fixed Clock so the output is the same every time.

## Null-heavy service refactored to Optional
Before (LegacySubscriptionService): every method returns null when something is
missing, so callers must remember a null check or they get a NullPointerException.

After (SubscriptionService):
- findById returns Optional<Subscription> (Optional.ofNullable(id).map(store::get)
  also handles a null id)
- findCustomerEmail chains map, filter and map, replacing three nested null checks
- getPlanName uses orElse("UNKNOWN")
- getById uses orElseThrow(() -> SubscriptionNotFoundException.forId(id))
- getCustomerEmailOrThrow uses orElseThrow with a different message

## Sample output
    S1  Arun     2026-06-15  2027-06-15  2027-06-22  192  7  ACTIVE
    S2  Bhavani  2025-12-01  2026-12-01  2026-12-11  0    6  IN_GRACE
    S3  Charan   2026-01-31  2026-02-28  2026-03-05  0    0  EXPIRED
    S4  Divya    2026-10-30  2026-12-30  2027-01-02  25   3  ACTIVE

    S4 expiry deadline (IST) : 2026-12-30 23:59:59 IST (+05:30)
    S4 expiry deadline (UTC) : 2026-12-30 18:29:59 UTC (+00:00)

    getById("S9")                 -> Subscription not found: S9
    getCustomerEmailOrThrow("S3") -> No email on file for subscription S3

How to run (JDK 17+):

    javac *.java
    java SubscriptionDemo
