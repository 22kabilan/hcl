import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class EmployeeDirectory {

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(105, "Elango", "Engineering", 82000),
                new Employee(101, "Arun", "Engineering", 95000),
                new Employee(110, "Janani", "HR", 48000),
                new Employee(103, "Charan", "Finance", 76000),
                new Employee(108, "Harini", "Sales", 61000),
                new Employee(102, "Bhavani", "HR", 52000),
                new Employee(107, "Gokul", "Engineering", 95000),
                new Employee(104, "Divya", "Finance", 88000),
                new Employee(109, "Ibrahim", "Sales", 57000),
                new Employee(106, "Fathima", "Engineering", 91000),
                new Employee(111, "Kavin", "Sales", 64000),
                new Employee(112, "Lakshmi", "Finance", 70000)
        ));

        System.out.println("=== 1. HashMap lookup by id ===");
        Map<Integer, Employee> directory = new HashMap<>();
        for (Employee e : employees) {
            directory.put(e.getId(), e);
        }
        System.out.println("Lookup 104 : " + directory.get(104));
        System.out.println("Lookup 999 : " + directory.get(999));
        System.out.println("Lookup 999 (with default): "
                + directory.getOrDefault(999, new Employee(0, "Unknown", "None", 0)));

        System.out.println("\n=== 2. Frequency count with merge ===");
        Map<String, Integer> headcount = new HashMap<>();
        for (Employee e : employees) {
            headcount.merge(e.getDepartment(), 1, Integer::sum);
        }
        headcount.forEach((dept, count) -> System.out.println(dept + " -> " + count));

        System.out.println("\n=== 3. TreeMap department report (sorted by department) ===");
        TreeMap<String, List<Employee>> byDepartment = new TreeMap<>();
        for (Employee e : employees) {
            byDepartment.computeIfAbsent(e.getDepartment(), key -> new ArrayList<>()).add(e);
        }
        for (Map.Entry<String, List<Employee>> entry : byDepartment.entrySet()) {
            double total = 0;
            for (Employee e : entry.getValue()) {
                total += e.getSalary();
            }
            System.out.printf("%-12s headcount=%d  total=%.2f  average=%.2f%n",
                    entry.getKey(), entry.getValue().size(), total, total / entry.getValue().size());
        }
        System.out.println("First department : " + byDepartment.firstKey());
        System.out.println("Last department  : " + byDepartment.lastKey());

        System.out.println("\n=== 4. Comparable: natural order by id ===");
        List<Employee> sortedById = new ArrayList<>(employees);
        Collections.sort(sortedById);
        sortedById.forEach(System.out::println);

        System.out.println("\n=== 5. Top 5 salaries (salary desc, then name, then id) ===");
        Comparator<Employee> topSalary = Comparator
                .comparingDouble(Employee::getSalary).reversed()
                .thenComparing(Employee::getName)
                .thenComparingInt(Employee::getId);
        List<Employee> ranked = new ArrayList<>(employees);
        ranked.sort(topSalary);
        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + ". " + ranked.get(i));
        }
    }
}
