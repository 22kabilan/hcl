import java.util.HashSet;
import java.util.Set;

/* AFTER: one responsibility per type; the service only coordinates. */
class UserValidator {
    void validate(String email) {
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");
    }
}

interface UserRepository {
    boolean exists(String email);
    void save(String email);
}

class InMemoryUserRepository implements UserRepository {
    private final Set<String> users = new HashSet<>();
    public boolean exists(String email) { return users.contains(email); }
    public void save(String email) { users.add(email); }
}

interface EmailSender {
    void send(String to, String message);
}

class ConsoleEmailSender implements EmailSender {
    public void send(String to, String message) { System.out.println("  email to " + to + ": " + message); }
}

class RegistrationService {
    private final UserValidator validator;
    private final UserRepository repository;   // abstraction
    private final EmailSender emailSender;     // abstraction

    RegistrationService(UserValidator validator, UserRepository repository, EmailSender emailSender) {
        this.validator = validator;
        this.repository = repository;
        this.emailSender = emailSender;
    }

    void register(String email) {
        validator.validate(email);
        if (repository.exists(email)) throw new IllegalStateException("Already registered");
        repository.save(email);
        emailSender.send(email, "Welcome!");
    }
}
