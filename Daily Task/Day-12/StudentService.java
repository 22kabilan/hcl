import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;

public class StudentService {
    private static final int PASS_MARK = 50;

    private final List<Student> students = new ArrayList<>();

    public void add(Student student) {
        Objects.requireNonNull(student, "student must not be null");
        if (findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException("Duplicate student id: " + student.getId());
        }
        students.add(student);
    }

    public List<Student> getAll() {
        return List.copyOf(students);
    }

    public Optional<Student> findById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    public List<Student> searchByName(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        String query = text.trim().toLowerCase();
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(query))
                .toList();
    }

    public OptionalDouble averageMarks() {
        return students.stream()
                .mapToInt(Student::getMarks)
                .average();
    }

    public int removeFailed() {
        int before = students.size();
        students.removeIf(s -> s.getMarks() < PASS_MARK);
        return before - students.size();
    }

    public List<Student> topN(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must not be negative: " + n);
        }
        return students.stream()
                .sorted(Comparator.comparingInt(Student::getMarks).reversed()
                        .thenComparing(Student::getName))
                .limit(n)
                .toList();
    }
}
