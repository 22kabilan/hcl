/** BEFORE: three reasons to change in one class. */
public class SrpBefore {
    private final java.util.Map<String, String> database = new java.util.HashMap<>();

    public void register(String email) {
        if (email == null || !email.contains("@"))                 // 1. validation rules
            throw new IllegalArgumentException("Invalid email");
        database.put(email, "ACTIVE");                             // 2. database access
        System.out.println("SMTP: welcome mail to " + email);      // 3. email sending
    }
}
