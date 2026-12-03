import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentServiceDraft {
    private final List<Student> students = new ArrayList<>();

    public void add(Student s) {
        students.add(s);
    }

    public List<Student> getAll() {
        return students;
    }

    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public List<Student> searchByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().equals(name)) {
                result.add(s);
            }
        }
        return result;
    }

    public int averageMarks() {
        int total = 0;
        for (Student s : students) {
            total += s.getMarks();
        }
        return total / students.size();
    }

    public void removeFailed() {
        for (Student s : students) {
            if (s.getMarks() < 50) {
                students.remove(s);
            }
        }
    }

    public List<Student> topN(int n) {
        Collections.sort(students, (a, b) -> b.getMarks() - a.getMarks());
        return students.subList(0, n);
    }
}
