package com.example.subscription.domain;

import java.util.Objects;

/**
 * Represents a student in the gamification system.
 */
public class Student {
    private final String name;
    private int completedCourses;
    private int credits;

    public Student(String name) {
        this.name = Objects.requireNonNull(name);
    }

    // Getters
    public String getName() { return name; }
    public int getCompletedCourses() { return completedCourses; }
    public int getCredits() { return credits; }

    // Helper method for test setup
    public void addCredits(int n) { this.credits += n; }

    public void completeCourse(double average) {
        this.completedCourses++;
        if (average > BusinessRules.PASSING_GRADE_THRESHOLD) {
            this.credits += BusinessRules.CREDITS_PER_APPROVED_COURSE;
        }
    }
}
