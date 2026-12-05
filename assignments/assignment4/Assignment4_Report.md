# Assignment 4 — Maven, IDE, and Debugging Report

## 1. Student Details & Metadata
- **Assignment**: Assignment 4 — Maven, IDE, and Debugging
- **Course / Track**: HCL Software Engineering / Java Development
- **Student Name**: Kabilan
- **Repository**: `22kabilan/hcl`
- **Working Directory**: `c:\Users\kabio\hcl\assignments\assignment4`

---

## 2. Problem Statement
The objectives of Assignment 4 are:
1. Create a Maven Java project adhering to standard directory structures.
2. Integrate an external dependency (`jackson-databind`) and document its necessity.
3. Execute standard Maven lifecycle phases (`clean`, `compile`, `test`, `package`).
4. Introduce, debug (via breakpoints and variable inspection), and correct a logical defect in Java code.
5. Analyze a stack trace to identify exception types, root causes, and debugging actions.

---

## 3. Approach & Architecture
- **Standard Maven Layout**:
  ```text
  assignment4/
  ├── pom.xml
  ├── src/
  │   ├── main/java/com/assignment4/
  │   │   ├── Calculator.java
  │   │   └── App.java
  │   └── test/java/com/assignment4/
  │       └── CalculatorTest.java
  └── StacktraceAnalysis.md
  ```
- **Build Automation**: Apache Maven 3.9.6 with Java 17 LTS compiler target.
- **Testing Framework**: JUnit 5 (`junit-jupiter`).

---

## 4. Implementation Details

### A. Maven Project Configuration (`pom.xml`)
- Declared project coordinates (`groupId`, `artifactId`, `version`).
- Configured Java 17 compiler source and target.
- Added **Jackson Databind** (`com.fasterxml.jackson.core:jackson-databind:2.15.2`) for JSON serialization.
- Added **JUnit 5** (`org.junit.jupiter:junit-jupiter:5.10.0`) for unit testing.

### B. Business Logic & Logical Defect (`Calculator.java`)
- **Original Buggy Code**:
  ```java
  public double calculateAverage(List<Integer> numbers) {
      int sum = 0;
      for (int num : numbers) { sum += num; }
      return sum / numbers.size(); // Integer division!
  }
  ```
- **Defect Identification & Variable Inspection**:
  - When passing `[10, 20, 35]` (sum = 65, size = 3), integer division `65 / 3` resulted in `21` instead of `21.666...`.
  - Using IDE variable inspection / JUnit assertion failure (`expected: <21.666...> but was: <21.0>`), the truncation was identified.
- **Corrected Code**:
  ```java
  public double calculateAverage(List<Integer> numbers) {
      int sum = 0;
      for (int num : numbers) { sum += num; }
      return (double) sum / numbers.size(); // Fixed with explicit cast
  }
  ```

---

## 5. Output and Test Evidence

### Maven Build and Test Execution
Running `mvn clean verify` executed compile, test, and package phases successfully:
```text
[INFO] Scanning for projects...
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  5.828 s
[INFO] Finished at: 2026-12-05T09:25:12+05:30
[INFO] ------------------------------------------------------------------------
```

### Application Execution Output
Running the application with Jackson dependency serialization:
```text
=== Assignment 4: Maven, IDE, and Debugging Demo ===
Scores: [85, 90, 78, 92]
Calculated Average: 86.25

--- JSON Output (External Dependency) ---
{
  "title" : "Assignment 4",
  "average" : 86.25,
  "success" : true
}
```

---

## 6. Learning Reflection
1. **Maven Lifecycle Management**: Understood how Maven standardizes project lifecycles (`clean`, `compile`, `test`, `package`, `verify`), managing transitive dependencies automatically via the Maven Central repository.
2. **External Dependencies**: Integrated Jackson Databind to demonstrate how enterprise Java applications leverage external libraries for JSON processing.
3. **Debugging Logical Defects**: Experienced firsthand how subtle logical bugs (such as integer division truncation) pass compilation without syntax errors and require unit tests and IDE variable inspection / debugging breakpoints to isolate and resolve.
4. **Stack Trace Analysis**: Practiced diagnosing Java 14+ enhanced `NullPointerException` messages to pinpoint exact class, line number, and root cause.
