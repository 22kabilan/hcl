# Stack Trace Analysis (Assignment 4 — Item 5)

## 1. Supplied Stack Trace
```text
java.lang.NullPointerException: Cannot invoke "com.assignment4.Calculator.calculateAverage(java.util.List)" because "this.calculator" is null
	at com.assignment4.AppService.processScores(AppService.java:42)
	at com.assignment4.App.main(App.java:15)
```

## 2. Exception Identification
- **Exception Type**: `java.lang.NullPointerException` (NPE)
- **Sub-message**: `Cannot invoke "com.assignment4.Calculator.calculateAverage(java.util.List)" because "this.calculator" is null`
  *(Note: This informative NPE format is standard in Java 14+)*

## 3. Likely Source of the Exception
- **File**: `AppService.java`
- **Line Number**: `42`
- **Method**: `processScores`
- **Root Cause**: The instance variable `calculator` inside `AppService` was never initialized (i.e. `this.calculator = new Calculator();` was omitted in the constructor or dependency injection setup), resulting in a null reference when attempting to call `.calculateAverage(...)`.

## 4. Next Debugging Step
1. **Navigate to the Source**: Open `AppService.java` at line 42 (`this.calculator.calculateAverage(...)`).
2. **Inspect Object State**: Set a breakpoint on the method preceding line 42 or at the constructor of `AppService`. Step through execution to verify whether `calculator` is `null`.
3. **Apply Correction**: Ensure the `Calculator` dependency is properly instantiated either via field initialization (`private Calculator calculator = new Calculator();`), constructor injection, or dependency injection framework (`@Autowired` / CDI).
