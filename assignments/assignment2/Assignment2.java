import java.util.List;
import java.util.Optional;

public class Assignment2 {
    private static final int PASS_MARK = 50;

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(101, "Arun",    78),
                new Student(102, "Bhavani", 45),
                new Student(103, "Charan",  92),
                new Student(104, "Divya",   50),
                new Student(105, "Elango",  33),
                new Student(106, "Fathima", 64),
                new Student(107, "Gokul",   49),
                new Student(108, "Harini",  85),
                new Student(109, "Ibrahim", 58),
                new Student(110, "Janani",  27)
        );

        long passedCount = students.stream()
                .filter(s -> s.marks() >= PASS_MARK)
                .count();

        int highestMark = students.stream()
                .mapToInt(Student::marks)
                .max()
                .orElse(0);

        double averageMark = students.stream()
                .mapToInt(Student::marks)
                .average()
                .orElse(0.0);

        System.out.println("=== Stream Results ===");
        System.out.println("Passed students : " + passedCount);
        System.out.println("Highest mark    : " + highestMark);
        System.out.printf("Average mark    : %.2f%n", averageMark);

        System.out.println("\n=== Optional Search ===");
        searchAndPrint(students, 103);
        searchAndPrint(students, 999);

        System.out.println();
        System.out.println(buildReport(students, passedCount, highestMark, averageMark));
    }

        static Optional<Student> findById(List<Student> students, int id) {
        return students.stream()
                .filter(s -> s.id() == id)
                .findFirst();
    }

    static void searchAndPrint(List<Student> students, int id) {
        findById(students, id).ifPresentOrElse(
                s -> System.out.println("Found: " + s.name() + " scored " + s.marks()
                        + " (Grade " + gradeFor(s.marks()) + ")"),
                () -> System.out.println("No student found with ID " + id)
        );
    }

        static String gradeFor(int marks) {
        return switch (marks / 10) {
            case 10, 9 -> "A+";
            case 8     -> "A";
            case 7     -> "B";
            case 6     -> "C";
            case 5     -> "D";
            default    -> "F";
        };
    }

        static String buildReport(List<Student> students, long passed, int highest, double average) {
        StringBuilder rows = new StringBuilder();
        for (Student s : students) {
            rows.append(String.format("%-6d %-10s %-6d %-5s%n",
                    s.id(), s.name(), s.marks(), gradeFor(s.marks())));
        }

        return """
                ==========================================
                           STUDENT RESULT REPORT
                ==========================================
                ID     Name       Marks  Grade
                ------------------------------------------
                %s------------------------------------------
                Total students : %d
                Passed         : %d
                Highest mark   : %d
                Average mark   : %.2f
                ==========================================
                """.formatted(rows, students.size(), passed, highest, average);
    }
}
