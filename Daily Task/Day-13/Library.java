import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Library {
    public static final int LOAN_DAYS = 14;
    public static final double FINE_PER_DAY = 2.0;

    private final Map<Integer, Book> books = new LinkedHashMap<>();
    private final Map<Integer, Member> members = new LinkedHashMap<>();
    private final List<IssueRecord> records = new ArrayList<>();

    public void addBook(Book book) {
        books.put(book.getId(), book);
    }

    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books.values());
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members.values());
    }

    public List<IssueRecord> getRecords() {
        return new ArrayList<>(records);
    }

    public IssueRecord issueBook(int bookId, int memberId, LocalDate issueDate) throws LibraryException {
        Book book = books.get(bookId);
        if (book == null) {
            throw new LibraryException("No book found with id " + bookId);
        }
        Member member = members.get(memberId);
        if (member == null) {
            throw new LibraryException("No member found with id " + memberId);
        }
        if (!book.isAvailable()) {
            throw new LibraryException("'" + book.getTitle() + "' is already issued");
        }
        if (!member.canBorrow()) {
            throw new LibraryException(member.getName() + " has reached the limit of "
                    + Member.MAX_BOOKS + " books");
        }
        IssueRecord record = new IssueRecord(bookId, memberId, issueDate, issueDate.plusDays(LOAN_DAYS));
        records.add(record);
        book.setAvailable(false);
        member.borrowed();
        return record;
    }

    public IssueRecord returnBook(int bookId, LocalDate returnDate) throws LibraryException {
        Book book = books.get(bookId);
        if (book == null) {
            throw new LibraryException("No book found with id " + bookId);
        }
        IssueRecord active = null;
        for (IssueRecord record : records) {
            if (record.getBookId() == bookId && record.isActive()) {
                active = record;
                break;
            }
        }
        if (active == null) {
            throw new LibraryException("'" + book.getTitle() + "' is not currently issued");
        }
        if (returnDate.isBefore(active.getIssueDate())) {
            throw new LibraryException("Return date cannot be before the issue date " + active.getIssueDate());
        }
        long lateDays = Math.max(0, ChronoUnit.DAYS.between(active.getDueDate(), returnDate));
        active.close(returnDate, lateDays * FINE_PER_DAY);
        book.setAvailable(true);
        members.get(active.getMemberId()).returned();
        return active;
    }
}
