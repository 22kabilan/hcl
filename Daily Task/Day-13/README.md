# Day 13 - 3-hour Practical: Library Management (console app)

## Task
Console application in plain Java that implements 2 core flows of the allocated project, following the "A1 Core Java" rubric.

> **Project used:** Library Management System. If your allocated project is different, keep this structure (model classes, one service class, custom exception, console menu) and replace the domain.

## Core flows
1. **Issue book flow:** validates the book id, member id, book availability and the member's borrowing limit (max 3), then records the loan with a 14-day due date.
2. **Return book flow:** finds the active loan, validates the return date, calculates the late fine (Rs.2 per day after the due date), and makes the book available again.

Supporting menu options: view books, view members, view issue history.

## Files
| File | Responsibility |
|------|----------------|
| `LibraryApp.java` | Console menu, input reading and validation (`Scanner`) |
| `Library.java` | Business logic for both flows (service class) |
| `Book.java`, `Member.java`, `IssueRecord.java` | Model classes with encapsulated fields |
| `LibraryException.java` | Custom checked exception for business-rule failures |

## Core Java concepts demonstrated
- Classes, encapsulation (private fields, getters), constructors
- Collections: `LinkedHashMap` for lookup by id, `ArrayList` for history
- Custom checked exception and `try/catch`
- Input validation: invalid numbers and dates re-prompt instead of crashing
- `java.time` (`LocalDate`, `ChronoUnit`) for due dates and fines
- Separation of concerns: UI, logic and data are in different classes
- Constants for rules (`LOAN_DAYS`, `FINE_PER_DAY`, `MAX_BOOKS`)

## Business rules handled
| Situation | Result |
|-----------|--------|
| Unknown book or member id | "No book found with id 9" |
| Book already issued | "'Effective Java' is already issued" |
| Member already has 3 books | limit message |
| Return of a book that is not issued | "'Clean Code' is not currently issued" |
| Return date before issue date | rejected |
| Return after due date | fine = late days x Rs.2 |
| Non-numeric or badly formatted input | asks again |

## Sample session
```
--- Issue a book ---
Book id: 1
Member id: 1
Issue date (yyyy-MM-dd, Enter for today): 2026-11-01
Issued successfully. Due date: 2026-11-15

--- Issue a book ---
Book id: 1
Cannot issue: 'Effective Java' is already issued

--- Return a book ---
Book id: 1
Return date (yyyy-MM-dd, Enter for today): 2026-11-20
Returned successfully.
Book was late. Fine: Rs.10.00 (Rs.2 per day)

--- Issue history ---
Book 1   Member 1   issued 2026-11-01 due 2026-11-15 returned 2026-11-20 fine Rs.10.00
```

## Run (JDK 17+)
```bash
javac *.java
java LibraryApp
```
