import java.util.List;

public class ServiceDemo {

    private static List<Student> sample() {
        return List.of(
                new Student(101, "Arun", 78),
                new Student(102, "Bhavani", 45),
                new Student(103, "Charan", 92),
                new Student(104, "Divya", 50),
                new Student(105, "Elango", 33),
                new Student(106, "Fathima", 64));
    }

    public static void main(String[] args) {
        System.out.println("##### POJO: vague vs specific prompt #####");
        StudentVague vague = new StudentVague();
        vague.setAge(-5);
        vague.setName(null);
        System.out.println("Vague POJO accepts invalid data: name=" + vague.getName() + ", age=" + vague.getAge());
        try {
            new Student(1, " ", 150);
        } catch (IllegalArgumentException e) {
            System.out.println("Specific POJO rejects invalid data: " + e.getMessage());
        }

        System.out.println("\n##### DRAFT service: issues #####");
        StudentServiceDraft draft = new StudentServiceDraft();
        sample().forEach(draft::add);

        System.out.println("Issue 1 (null on missing id): findById(999) = " + draft.findById(999));
        try {
            draft.findById(999).getName();
        } catch (NullPointerException e) {
            System.out.println("          -> NullPointerException when the caller uses the result");
        }

        draft.getAll().clear();
        System.out.println("Issue 2 (leaked internal list): caller cleared it, size is now " + draft.getAll().size());

        try {
            draft.averageMarks();
        } catch (ArithmeticException e) {
            System.out.println("Issue 3 (empty list): ArithmeticException - " + e.getMessage());
        }
        sample().forEach(draft::add);
        System.out.println("Issue 3b (integer division): average of 78,45,92,50,33,64 = " + draft.averageMarks()
                + " (real value 60.33)");

        draft.add(new Student(104, "Duplicate", 10));
        System.out.println("Issue 4 (no duplicate check): size is " + draft.getAll().size() + " after adding id 104 twice");

        System.out.println("Issue 5 (case-sensitive search): searchByName(\"arun\") found "
                + draft.searchByName("arun").size() + " result(s)");

        try {
            draft.removeFailed();
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("Issue 6 (remove while iterating): ConcurrentModificationException");
        }

        StudentServiceDraft draft2 = new StudentServiceDraft();
        sample().forEach(draft2::add);
        draft2.topN(2);
        System.out.println("Issue 7 (topN sorts internal list): order of ids now "
                + draft2.getAll().stream().map(Student::getId).toList());
        try {
            draft2.topN(50);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("          -> topN(50) throws IndexOutOfBoundsException");
        }

        System.out.println("\n##### FIXED service #####");
        StudentService service = new StudentService();
        sample().forEach(service::add);

        System.out.println("Fix 1: findById(999) = " + service.findById(999)
                + " | findById(103) = " + service.findById(103).map(Student::getName).orElse("none"));

        try {
            service.getAll().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("Fix 2: getAll() returns an unmodifiable copy, clear() rejected");
        }

        System.out.println("Fix 3: average = " + String.format("%.2f", service.averageMarks().orElse(0))
                + " | empty service average = " + new StudentService().averageMarks());

        try {
            service.add(new Student(104, "Duplicate", 10));
        } catch (IllegalArgumentException e) {
            System.out.println("Fix 4: " + e.getMessage());
        }

        System.out.println("Fix 5: searchByName(\"ARUN\") found " + service.searchByName("ARUN").size() + " result(s)");

        System.out.println("Fix 6: removeFailed() removed " + service.removeFailed() + " students, "
                + service.getAll().size() + " remain");

        System.out.println("Fix 7: topN(2) = " + service.topN(2).stream().map(Student::getName).toList()
                + ", topN(50) = " + service.topN(50).size() + " students, internal order unchanged: "
                + service.getAll().stream().map(Student::getId).toList());
    }
}
