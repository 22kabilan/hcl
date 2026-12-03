import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Assignment1 {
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

        System.out.println("=== All Students ===");
        students.forEach(System.out::println);

        Predicate<Student> hasPassed = student -> student.marks() >= 50;

        Function<Student, String> toDisplayString = student ->
                String.format("ID: %d | Name: %-8s | Marks: %d",
                        student.id(), student.name(), student.marks());

        Consumer<String> printer = System.out::println;

        System.out.println("\n=== Students who scored 50 or above ===");
        students.stream()
                .filter(hasPassed)
                .map(toDisplayString)
                .forEach(printer);
    }
}
