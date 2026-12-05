package com.assignment4;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    public void testCalculateAverage() {
        Calculator calc = new Calculator();
        List<Integer> numbers = Arrays.asList(10, 20, 30);
        // Sum = 60, count = 3. Expected average = 20.0
        assertEquals(20.0, calc.calculateAverage(numbers), 0.001);
    }

    @Test
    public void testCalculateAverageWithFractionalResult() {
        Calculator calc = new Calculator();
        List<Integer> numbers = Arrays.asList(10, 20, 35);
        // Sum = 65, count = 3. Expected average = 21.666...
        // Note: With the logical defect (integer division `sum / size`), 65 / 3 = 21.0
        // After fixing to `(double) sum / size`, it will equal 21.666...
        double expected = 65.0 / 3.0;
        assertEquals(expected, calc.calculateAverage(numbers), 0.001);
    }

    @Test
    public void testApplyDiscount() {
        Calculator calc = new Calculator();
        assertEquals(90.0, calc.applyDiscount(100.0, 10.0), 0.001);
    }
}
