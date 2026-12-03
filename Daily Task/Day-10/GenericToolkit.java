import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GenericToolkit {

    public static void main(String[] args) {
        pairDemo();
        boxDemo();
        maxDemo();
        wildcardDemo();
        csvDemo();
        closeOrderDemo();
        suppressedDemo();
    }

    private static void pairDemo() {
        System.out.println("=== 1. Pair<K, V> ===");
        Pair<String, Integer> student = Pair.of("Arun", 78);
        Pair<Integer, String> swapped = student.swap();
        System.out.println("pair    : " + student);
        System.out.println("swapped : " + swapped);
        System.out.println("key=" + student.getKey() + ", value=" + student.getValue());
    }

    private static void boxDemo() {
        System.out.println("\n=== 2. Box<T extends Number> ===");
        Box<Integer> intBox = new Box<>(42);
        Box<Double> doubleBox = new Box<>(3.14);
        System.out.println(intBox + " doubleValue=" + intBox.doubleValue());
        System.out.println(doubleBox + " doubleValue=" + doubleBox.doubleValue());
        System.out.println("intBox > doubleBox : " + intBox.isGreaterThan(doubleBox));
    }

    private static void maxDemo() {
        System.out.println("\n=== 3. <T extends Comparable<T>> max() ===");
        System.out.println("max of Integers : " + Toolkit.max(List.of(7, 42, 19, 3)));
        System.out.println("max of Strings  : " + Toolkit.max(List.of("pear", "apple", "zebra", "mango")));
        System.out.println("max of Doubles  : " + Toolkit.max(List.of(2.5, 9.75, 1.0)));
        try {
            Toolkit.max(new ArrayList<Integer>());
        } catch (IllegalArgumentException e) {
            System.out.println("empty list      : " + e.getMessage());
        }
    }

    private static void wildcardDemo() {
        System.out.println("\n=== 4. Wildcards ===");
        List<Integer> integers = List.of(1, 2, 3, 4);
        List<Double> doubles = List.of(1.5, 2.5);
        System.out.println("sum(List<? extends Number>) integers : " + Toolkit.sum(integers));
        System.out.println("sum(List<? extends Number>) doubles  : " + Toolkit.sum(doubles));

        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        Toolkit.fillWithIntegers(numbers, 3);
        Toolkit.fillWithIntegers(objects, 2);
        System.out.println("fillWithIntegers(List<? super Integer>) numbers : " + numbers);
        System.out.println("fillWithIntegers(List<? super Integer>) objects : " + objects);

        System.out.println("printAll(List<?>) :");
        Toolkit.printAll(List.of("text", 10, 2.5, true));
    }

    private static void csvDemo() {
        System.out.println("\n=== 5. Read products.csv (try-with-resources) ===");
        try {
            List<ProductCsvReader.Product> products = ProductCsvReader.read("products.csv");
            System.out.println("  Loaded " + products.size() + " valid products:");
            products.forEach(p -> System.out.println("  " + p));
        } catch (IOException e) {
            System.out.println("  Could not read file: " + e.getMessage());
        }

        System.out.println("  Trying a missing file:");
        try {
            ProductCsvReader.read("missing.csv");
        } catch (IOException e) {
            System.out.println("  Could not read file: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }

    private static void closeOrderDemo() {
        System.out.println("\n=== 6. AutoCloseable close order ===");
        try (Resource a = new Resource("A");
             Resource b = new Resource("B");
             Resource c = new Resource("C")) {
            a.use();
            b.use();
            c.use();
            System.out.println("  -- end of try block --");
        }
        System.out.println("  Resources are closed in reverse order of opening: C, B, A");
    }

    private static void suppressedDemo() {
        System.out.println("\n=== 7. Exception in body and in close() ===");
        try (Resource first = new Resource("First", true);
             Resource second = new Resource("Second", true)) {
            first.use();
            throw new RuntimeException("body failed");
        } catch (RuntimeException e) {
            System.out.println("  Caught    : " + e.getMessage());
            for (Throwable t : e.getSuppressed()) {
                System.out.println("  Suppressed: " + t.getMessage());
            }
        }
    }
}
