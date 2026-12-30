# Assignment 10: SOLID and Design Patterns

Run with `./run.sh` (JDK 17+). On Windows:

    javac -d build src/*.java
    java -cp build Main
    java -cp build Tests

Saved results are in `output/`.

## 1. Single Responsibility violation
`src/SrpBefore.java` validates input, stores data and sends email. A change to validation rules, the database
or the mail provider would each force an edit to the same class.

The refactor in `src/Registration.java` splits this into `UserValidator`, `UserRepository`, `EmailSender`
and `RegistrationService`, which only coordinates the steps.

## 2. Strategy
`DiscountStrategy` has three interchangeable algorithms: `NoDiscount`, `PercentageDiscount` and `FlatDiscount`.
`CheckoutService` works with any of them without changes.

## 3. Constructor injection
`RegistrationService` receives `UserRepository` and `EmailSender` interfaces through its constructor.
It never creates concrete classes itself, so `Tests` can pass in a fake sender.

## 4. One use case for each pattern
| Pattern | Use case | In the code |
|---|---|---|
| Factory | Pick email or SMS from a user's preference | `NotificationFactory` |
| Adapter | Fit an old SMS library into our `send` method | `SmsAdapter` |
| Repository | Keep storage details away from business logic | `UserRepository` |
| Builder | Create a report with several optional fields | `Report.Builder` |

The SMS adapter reuses `EmailSender` to keep the example small. In a real project, rename it to `MessageSender`.

## 5. Why unnecessary patterns hurt
A pattern adds interfaces, classes and indirection. When there is a real need, such as several algorithms or
an unstable external API, that cost buys flexibility. Without one, a reader must jump through many files to
follow simple behaviour, every change touches more places, and the abstraction is often built around a guess
that turns out to be wrong. For example, a factory that can only ever create one class adds nothing over `new`.
Start with the simplest design and introduce a pattern when a concrete problem appears.

These examples are deliberately small to demonstrate each idea; a real application this size would need fewer.
