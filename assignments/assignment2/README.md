# Assignment 2 - Modern Java (8-21)

## Task
1. Build a Stream pipeline to calculate the number of passed students, highest mark and average mark.
2. Use `Optional` to safely handle a student search that may return no result.
3. Create a text-block based report and use a switch expression to map marks to grades.

## Files
- `Student.java` - record with `id`, `name`, `marks`
- `Assignment2.java` - streams, Optional search, text-block report, switch expression

## How it works
- **Streams:** `filter` + `count` for passed students, `mapToInt` + `max` for highest mark, `mapToInt` + `average` for the average.
- **Optional:** `findById` returns `Optional<Student>`; `ifPresentOrElse` handles found and not-found cases without null checks.
- **Switch expression:** `marks / 10` mapped to grades (A+ 90+, A 80s, B 70s, C 60s, D 50s, F below 50).
- **Text block:** the report is built with `""" ... """` and `.formatted(...)`.

## Run (JDK 17+)
```bash
javac *.java
java Assignment2
```

## Output
```
Passed students : 6
Highest mark    : 92
Average mark    : 58.10

Found: Charan scored 92 (Grade A+)
No student found with ID 999
```
(followed by the full result report table)
