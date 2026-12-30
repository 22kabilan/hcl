/* Factory: choose which implementation to create from runtime input. */
class NotificationFactory {
    static EmailSender create(String channel) {
        return switch (channel) {
            case "email" -> new ConsoleEmailSender();
            case "sms" -> new SmsAdapter(new LegacySmsClient());
            default -> throw new IllegalArgumentException("Unknown channel: " + channel);
        };
    }
}

/* Adapter: make an incompatible third-party API fit our interface. */
class LegacySmsClient {
    void pushText(String body, long phone) { System.out.println("  sms to " + phone + ": " + body); }
}

class SmsAdapter implements EmailSender {   // EmailSender acts as the common "send" contract
    private final LegacySmsClient client;
    SmsAdapter(LegacySmsClient client) { this.client = client; }
    public void send(String to, String message) { client.pushText(message, Long.parseLong(to)); }
}

/* Builder: readable construction of an object with optional fields. */
record Report(String title, String author, String footer) {
    static Builder builder(String title) { return new Builder(title); }

    static class Builder {
        private final String title;
        private String author = "unknown";
        private String footer = "";
        private Builder(String title) { this.title = title; }
        Builder author(String a) { author = a; return this; }
        Builder footer(String f) { footer = f; return this; }
        Report build() { return new Report(title, author, footer); }
    }
}
