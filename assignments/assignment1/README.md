# Assignment 1

## Task
1. Create a `Student` class/record with student ID, name and marks. Store at least ten students in a collection.
2. Use `Predicate` to filter students who scored 50 or above, `Function` to convert each student into a display string, and `Consumer` to print the result.

## Files
- `Student.java` - record with `id`, `name`, `marks`
- `Assignment1.java` - 10 students in a `List`, plus the Predicate / Function / Consumer pipeline

## How it works
| Interface | Used for |
|-----------|----------|
| `Predicate<Student>` | keeps students with marks >= 50 |
| `Function<Student, String>` | converts a student to a display string |
| `Consumer<String>` | prints the string |

## Run (JDK 17+)
```bash
javac *.java
java Assignment1
```

## Output
```
=== Students who scored 50 or above ===
ID: 101 | Name: Arun     | Marks: 78
ID: 103 | Name: Charan   | Marks: 92
ID: 104 | Name: Divya    | Marks: 50
ID: 106 | Name: Fathima  | Marks: 64
ID: 108 | Name: Harini   | Marks: 85
ID: 109 | Name: Ibrahim  | Marks: 58
```
