public class Main {
    public static void main(String[] args) {
        System.out.println("== 1 & 3. SRP refactor with constructor injection ==");
        RegistrationService service = new RegistrationService(
                new UserValidator(), new InMemoryUserRepository(), new ConsoleEmailSender());
        service.register("ravi@example.com");
        for (String bad : new String[] {"ravi@example.com", "not-an-email"}) {
            try {
                service.register(bad);
            } catch (RuntimeException e) {
                System.out.println("  rejected " + bad + ": " + e.getMessage());
            }
        }

        System.out.println("== 2. Strategy (amount Rs 1000.00) ==");
        DiscountStrategy[] strategies = {new NoDiscount(), new PercentageDiscount(10), new FlatDiscount(15000)};
        for (DiscountStrategy s : strategies) {
            long total = new CheckoutService(s).total(100000);
            System.out.printf("  %-18s Rs %d.%02d%n", s.getClass().getSimpleName(), total / 100, total % 100);
        }

        System.out.println("== 4. Factory, Adapter, Builder (Repository is shown in 1) ==");
        NotificationFactory.create("email").send("ravi@example.com", "Order shipped");
        NotificationFactory.create("sms").send("9000000000", "Order shipped");
        System.out.println("  " + Report.builder("Sales").author("Ravi").build());
    }
}
