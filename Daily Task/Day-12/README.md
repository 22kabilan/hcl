# Day 12 - Prompt & Review Drill

## Task
1. Generate a `Student` POJO with a vague prompt and a specific prompt, then compare.
2. Generate a `StudentService` and log at least 5 issues found and fixed.

## Files
| File | Purpose |
|------|---------|
| `StudentVague.java` | Output of the **vague** prompt (renamed from `Student` so both can sit in one folder) |
| `Student.java` | Output of the **specific** prompt |
| `StudentServiceDraft.java` | First-draft `StudentService` as generated, with the problems left in |
| `StudentService.java` | Reviewed and fixed version |
| `ServiceDemo.java` | Triggers every issue in the draft and shows the fix working |

---

## Part 1 - Vague prompt vs specific prompt

### Prompt A (vague)
> Make a Student class in Java.

### Prompt B (specific)
> Write a Java 17 class `Student` in the default package with fields `int id`, `String name`, `int marks`. Make it immutable: `final` class, `private final` fields, no setters. The constructor must validate: id > 0, name not null/blank (trim it), marks between 0 and 100, throwing `IllegalArgumentException` with a clear message. Implement `Comparable<Student>` by id, `equals`/`hashCode` based on id only, and a readable `toString`. No external libraries and no comments.

### Comparison
| Aspect | Vague prompt (`StudentVague`) | Specific prompt (`Student`) |
|--------|-------------------------------|-----------------------------|
| Fields | `name`, `age`, `course` (the tool guessed) | `id`, `name`, `marks` (what the assignment needs) |
| Mutability | Mutable: setters for every field | Immutable: `final` fields, no setters |
| Validation | None: accepts `null` name and age `-5` | Constructor rejects bad id, blank name, marks outside 0-100 |
| `equals` / `hashCode` | Missing: breaks in `HashSet` / `HashMap` | Based on id |
| `Comparable` | No: cannot be sorted directly | Yes, by id |
| `toString` | Missing: prints `StudentVague@1b6d3586` | Readable |
| Usable without edits | No: needed 5 manual changes | Yes |

**Conclusion:** the output is only as good as the constraints in the prompt. The vague prompt produced a generic bean that compiles but hides bugs (invalid data, broken collections). The specific prompt produced code that was ready to use. Specific prompts should state: field names and types, mutability, validation rules, interfaces to implement, Java version and style limits.

---

## Part 2 - StudentService review log

### Prompt used
> Write a `StudentService` class that stores students and supports add, find by id, search by name, average marks, remove failed students (below 50) and top N by marks.

The first draft is `StudentServiceDraft.java`. I reviewed it line by line, then ran `ServiceDemo` to prove each problem was real.

### Issues found and fixed
| # | Issue in draft | Why it is a problem | Fix in `StudentService.java` |
|---|----------------|---------------------|------------------------------|
| 1 | `findById` returns `null` when not found | Caller gets a `NullPointerException` if they forget a null check | Returns `Optional<Student>` |
| 2 | `getAll()` returns the internal list | Caller can `clear()` or modify it and corrupt the service state | Returns `List.copyOf(students)` (unmodifiable copy) |
| 3 | `averageMarks()` divides `int` by `students.size()` | `ArithmeticException` on an empty list, and integer division truncates (60 instead of 60.33) | Returns `OptionalDouble` using `mapToInt(...).average()` |
| 4 | `add()` allows null and duplicate ids | Two students with id 104 in the list; `null` crashes later | `Objects.requireNonNull` and a duplicate-id check throwing `IllegalArgumentException` |
| 5 | `searchByName` uses `equals` | Searching "arun" never finds "Arun"; also crashes if the argument is null | Case-insensitive `contains`, null/blank returns empty list |
| 6 | `removeFailed()` removes inside a for-each loop | `ConcurrentModificationException` | `students.removeIf(...)`, returns the number removed |
| 7 | `topN` sorts the internal list in place and uses `subList` | Silently reorders stored data; `topN(50)` throws `IndexOutOfBoundsException`; `subList` is a live view | Sorts a stream copy, `limit(n)`, rejects negative n, returns an independent list |
| 8 | Sort used `b.getMarks() - a.getMarks()` with no tiebreaker | Subtraction can overflow in general and ties have no defined order | `Comparator.comparingInt(...).reversed().thenComparing(Student::getName)` |
| 9 | Magic number `50` hard-coded | Hard to change or understand | `PASS_MARK` constant |

### Demo output (from `ServiceDemo`)
```
Issue 1 (null on missing id): findById(999) = null
Issue 2 (leaked internal list): caller cleared it, size is now 0
Issue 3 (empty list): ArithmeticException - / by zero
Issue 3b (integer division): average ... = 60 (real value 60.33)
Issue 4 (no duplicate check): size is 7 after adding id 104 twice
Issue 5 (case-sensitive search): searchByName("arun") found 0 result(s)
Issue 6 (remove while iterating): ConcurrentModificationException
Issue 7 (topN sorts internal list): order of ids now [103, 101, 106, 104, 102, 105]
...
Fix 1: findById(999) = Optional.empty | findById(103) = Charan
Fix 3: average = 60.33 | empty service average = OptionalDouble.empty
Fix 6: removeFailed() removed 2 students, 4 remain
Fix 7: topN(2) = [Charan, Arun], topN(50) = 4 students, internal order unchanged
```

### Lesson
Generated code compiles and looks reasonable, but it needs a review pass focused on: null handling, empty inputs, leaked mutable state, duplicates, modification during iteration, and numeric edge cases. Running small demos that trigger each suspected bug turns a guess into evidence.

## Run (JDK 17+)
```bash
javac *.java
java ServiceDemo
```
