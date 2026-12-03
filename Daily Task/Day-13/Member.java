public class Member {
    public static final int MAX_BOOKS = 3;

    private final int id;
    private final String name;
    private int borrowedCount;

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public boolean canBorrow() {
        return borrowedCount < MAX_BOOKS;
    }

    public void borrowed() {
        borrowedCount++;
    }

    public void returned() {
        borrowedCount--;
    }

    @Override
    public String toString() {
        return String.format("%-4d %-15s borrowed %d/%d", id, name, borrowedCount, MAX_BOOKS);
    }
}
