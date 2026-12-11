import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int semester;
    private List<Integer> marks;

    public Student(int studentId, String studentName, String department, int semester, List<Integer> marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.marks = List.copyOf(marks);
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public List<Integer> getMarks() {
        return marks;
    }

    public int getTotalMarks() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    public double getPercentage() {
        return getTotalMarks() / 3.0;
    }

    @Override
    public String toString() {
        return "ID: " + studentId
                + " | Name: " + studentName
                + " | Dept: " + department
                + " | Sem: " + semester
                + " | Marks: " + marks
                + " | Total: " + getTotalMarks()
                + " | Percentage: " + String.format("%.2f", getPercentage()) + "%";
    }
}

public class Main {
    public static void main(String[] args) {

        List<Student> students = List.of(
                new Student(101, "Arjun", "CSE", 5, List.of(88, 92, 85)),
                new Student(102, "Meera", "IT", 5, List.of(78, 81, 79)),
                new Student(103, "Karthik", "ECE", 3, List.of(65, 70, 68)),
                new Student(104, "Divya", "CSE", 5, List.of(95, 91, 94)),
                new Student(105, "Vikram", "MECH", 7, List.of(72, 69, 74)),
                new Student(106, "Ananya", "IT", 3, List.of(89, 86, 90)),
                new Student(107, "Rohan", "ECE", 5, List.of(82, 77, 80)),
                new Student(108, "Sneha", "CSE", 7, List.of(60, 64, 62)),
                new Student(109, "Pranav", "MECH", 3, List.of(84, 88, 81)),
                new Student(110, "Kavya", "IT", 7, List.of(91, 93, 89))
        );

        System.out.println("1. All Student Details:");
        students.forEach(student -> System.out.println(student));

        System.out.println("\n2. Students Who Scored More Than 75%:");
        Predicate<Student> isAbove75 = student -> student.getPercentage() > 75.0;
        List<Student> topPerformers = students.stream()
                .filter(isAbove75)
                .toList();
        topPerformers.forEach(student -> System.out.println(student));

        System.out.println("\n3. Average Total Marks of All Students:");
        double averageMarks = students.stream()
                .mapToDouble(student -> student.getTotalMarks())
                .average()
                .orElse(0.0);
        System.out.printf("Average Marks: %.2f%n", averageMarks);

        System.out.println("\n4. Student With Highest Total Marks:");
        Optional<Student> topper = students.stream()
                .max(Comparator.comparingInt(student -> student.getTotalMarks()));
        topper.ifPresent(student -> System.out.println("Topper: " + student));

        System.out.println("\n5. Students Grouped By Department:");
        Map<String, List<Student>> deptGroups = students.stream()
                .collect(Collectors.groupingBy(student -> student.getDepartment()));
        deptGroups.forEach((dept, list) -> {
            System.out.println("Department: " + dept);
            list.forEach(s -> System.out.println("  - " + s.getStudentName() + " (" + s.getTotalMarks() + ")"));
        });

        System.out.println("\n6. Students Sorted By Total Marks (Highest to Lowest):");
        List<Student> sortedStudents = students.stream()
                .sorted(Comparator.comparingInt((Student student) -> student.getTotalMarks()).reversed())
                .toList();
        sortedStudents.forEach(student -> System.out.println(student));

        System.out.println("\n7. Search For an Unavailable Student Record (ID 999):");
        Optional<Student> missingStudent = students.stream()
                .filter(s -> s.getStudentId() == 999)
                .findFirst();
        if (missingStudent.isPresent()) {
            System.out.println(missingStudent.get());
        } else {
            System.out.println("Student record not found.");
        }

        System.out.println("\n8. Department-Wise Performance Report (Async):");
        CompletableFuture<Void> reportTask = CompletableFuture.runAsync(() -> {
            deptGroups.forEach((dept, list) -> {
                double deptAvg = list.stream()
                        .mapToDouble(student -> student.getPercentage())
                        .average()
                        .orElse(0.0);
                System.out.printf("Dept: %s | Total Students: %d | Average Percentage: %.2f%%%n",
                        dept, list.size(), deptAvg);
            });
        });

        reportTask.join();
    }
}