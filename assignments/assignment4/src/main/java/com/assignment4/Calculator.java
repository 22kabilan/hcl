package com.assignment4;

import java.util.List;

public class Calculator {

    /**
     * Calculates the average of a list of numbers.
     * LOGICAL DEFECT: Integer division is used instead of floating-point division, 
     * leading to truncation of fractional parts.
     */
    public double calculateAverage(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0.0;
        }
        
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        
        // FIXED CODE: Cast sum to double to perform floating-point division
        return (double) sum / numbers.size();
    }

    /**
     * Calculates final price after discount percentage.
     */
    public double applyDiscount(double price, double discountPercentage) {
        if (price < 0 || discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Invalid price or discount percentage");
        }
        return price - (price * discountPercentage / 100.0);
    }
}
