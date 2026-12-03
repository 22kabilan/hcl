import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class LibraryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        seedData();
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> showBooks();
                case 2 -> showMembers();
                case 3 -> issueFlow();
                case 4 -> returnFlow();
                case 5 -> showHistory();
                case 0 -> running = false;
                default -> System.out.println("Invalid choice, please pick 0-5.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void seedData() {
        library.addBook(new Book(1, "Effective Java", "Joshua Bloch"));
        library.addBook(new Book(2, "Clean Code", "Robert C. Martin"));
        library.addBook(new Book(3, "Head First Java", "Kathy Sierra"));
        library.addBook(new Book(4, "Java Concurrency in Practice", "Brian Goetz"));
        library.addBook(new Book(5, "Introduction to Algorithms", "Thomas Cormen"));
        library.addMember(new Member(1, "Arun"));
        library.addMember(new Member(2, "Bhavani"));
        library.addMember(new Member(3, "Charan"));
    }

    private static void printMenu() {
        System.out.println("\n===== LIBRARY MANAGEMENT =====");
        System.out.println("1. View books");
        System.out.println("2. View members");
        System.out.println("3. Issue a book");
        System.out.println("4. Return a book");
        System.out.println("5. View issue history");
        System.out.println("0. Exit");
    }

    private static void showBooks() {
        System.out.println("\nID   Title                        Author             Status");
        library.getBooks().forEach(System.out::println);
    }

    private static void showMembers() {
        System.out.println("\nID   Name");
        library.getMembers().forEach(System.out::println);
    }

    private static void issueFlow() {
        System.out.println("\n--- Issue a book ---");
        showBooks();
        int bookId = readInt("Book id: ");
        int memberId = readInt("Member id: ");
        LocalDate date = readDate("Issue date (yyyy-MM-dd, Enter for today): ");
        try {
            IssueRecord record = library.issueBook(bookId, memberId, date);
            System.out.println("Issued successfully. Due date: " + record.getDueDate());
        } catch (LibraryException e) {
            System.out.println("Cannot issue: " + e.getMessage());
        }
    }

    private static void returnFlow() {
        System.out.println("\n--- Return a book ---");
        int bookId = readInt("Book id: ");
        LocalDate date = readDate("Return date (yyyy-MM-dd, Enter for today): ");
        try {
            IssueRecord record = library.returnBook(bookId, date);
            System.out.println("Returned successfully.");
            if (record.getFine() > 0) {
                System.out.printf("Book was late. Fine: Rs.%.2f (Rs.%.0f per day)%n",
                        record.getFine(), Library.FINE_PER_DAY);
            } else {
                System.out.println("Returned on time. No fine.");
            }
        } catch (LibraryException e) {
            System.out.println("Cannot return: " + e.getMessage());
        }
    }

    private static void showHistory() {
        System.out.println("\n--- Issue history ---");
        if (library.getRecords().isEmpty()) {
            System.out.println("No records yet.");
            return;
        }
        library.getRecords().forEach(System.out::println);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return 0;
            }
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return LocalDate.now();
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(line);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use the format yyyy-MM-dd.");
            }
        }
    }
}
