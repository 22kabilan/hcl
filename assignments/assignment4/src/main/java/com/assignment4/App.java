package com.assignment4;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Assignment 4: Maven, IDE, and Debugging Demo ===");

        Calculator calc = new Calculator();
        List<Integer> scores = Arrays.asList(85, 90, 78, 92);
        
        double avg = calc.calculateAverage(scores);
        System.out.println("Scores: " + scores);
        System.out.println("Calculated Average: " + avg);

        // Demonstrate external dependency (Jackson)
        try {
            ObjectMapper mapper = new ObjectMapper();
            ReportData report = new ReportData("Assignment 4", avg, true);
            String jsonOutput = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(report);
            System.out.println("\n--- Jackson JSON Output (External Dependency) ---");
            System.out.println(jsonOutput);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static class ReportData {
        private String title;
        private double average;
        private boolean success;

        public ReportData(String title, double average, boolean success) {
            this.title = title;
            this.average = average;
            this.success = success;
        }

        public String getTitle() { return title; }
        public double getAverage() { return average; }
        public boolean isSuccess() { return success; }
    }
}
