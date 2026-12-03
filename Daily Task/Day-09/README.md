# Day 9 - Employee Directory

## Task
HashMap lookup, frequency count with `merge`, TreeMap department report, `Comparable` by id, top-5 salary `Comparator` chain, and a missing-`hashCode` bug demo with the fix.

## Files
- `Employee.java` - id, name, department, salary. Implements `Comparable<Employee>` (by id); `equals`/`hashCode` on id
- `EmployeeDirectory.java` - all five directory features
- `HashCodeBugDemo.java` - the `hashCode` bug and its fix

## What is covered
| Requirement | Where |
|-------------|-------|
| HashMap lookup | `Map<Integer, Employee>`; `get`, and `getOrDefault` for a missing id |
| Frequency count with merge | `headcount.merge(dept, 1, Integer::sum)` |
| TreeMap department report | `TreeMap<String, List<Employee>>` with `computeIfAbsent`; prints headcount, total and average salary in department order |
| Comparable by id | `Employee.compareTo` + `Collections.sort(list)` |
| Top-5 salary Comparator chain | `comparingDouble(getSalary).reversed().thenComparing(getName).thenComparingInt(getId)` |
| Missing-hashCode bug and fix | `BadKey` vs `GoodKey` in `HashCodeBugDemo` |

## The hashCode bug
`BadKey` overrides `equals()` but not `hashCode()`. Two equal keys then get different identity hash codes, so a `HashMap` looks in the wrong bucket:

| | `BadKey` (bug) | `GoodKey` (fixed) |
|---|---|---|
| `a.equals(b)` | true | true |
| `map.get(b)` | **null** | Arun |
| `map.containsKey(b)` | **false** | true |
| `HashSet` size after adding two equal keys | **2** | 1 |

Fix: whenever `equals()` is overridden, override `hashCode()` using the same fields (`Objects.hash(code)`).

## Run (JDK 17+)
```bash
javac *.java
java EmployeeDirectory
java HashCodeBugDemo
```
