# Day 10 - Generic Toolkit

## Task
`Pair<K,V>`, `Box<T extends Number>`, `<T extends Comparable<T>> max()`, wildcard methods, reading `products.csv` with try-with-resources, and a custom `AutoCloseable` that shows close order.

## Files
- `Pair.java` - generic key/value pair with `of()` and `swap()`
- `Box.java` - bounded type `T extends Number`
- `Toolkit.java` - `max()` and the wildcard methods
- `ProductCsvReader.java` - reads the CSV with try-with-resources
- `Resource.java` - custom `AutoCloseable`
- `GenericToolkit.java` - main class running every demo
- `products.csv` - sample data (contains 2 deliberately bad lines)

## What is covered
| Requirement | Implementation |
|-------------|----------------|
| `Pair<K,V>` | two type parameters, static factory `Pair.of`, `swap()` returns `Pair<V,K>` |
| `Box<T extends Number>` | upper bound lets the class call `doubleValue()`; `Box<String>` will not compile |
| `max()` | `<T extends Comparable<T>> T max(List<T>)` works for Integer, String, Double |
| Wildcards | `sum(List<? extends Number>)` (read only, PECS "producer"), `fillWithIntegers(List<? super Integer>)` (write, "consumer"), `printAll(List<?>)` |
| CSV reading | `try (BufferedReader reader = Files.newBufferedReader(...))`; the reader is closed automatically, bad lines are skipped, missing file is handled |
| Close order | resources close in the **reverse** order they were opened |

## Close order output
```
Opened  A
Opened  B
Opened  C
...
Closed  C
Closed  B
Closed  A
```

When the body and `close()` both throw, the body's exception is the one caught and the `close()` exceptions are attached as **suppressed** exceptions (`e.getSuppressed()`).

## Run (JDK 17+)
Run from inside this folder so `products.csv` is found.
```bash
javac *.java
java GenericToolkit
```
