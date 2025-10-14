package com.example.subscription.service;

import com.example.subscription.domain.Student;
import org.springframework.stereotype.Service;

/**
 * Orchestrates the gamification logic.
 */
@Service
public class GamificationService {

    public void completeCourseWithGamification(Student student, double average) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (Double.isNaN(average) || average < 0.0 || average > 10.0) {
            throw new IllegalArgumentException("Average must be a value between 0.0 and 10.0.");
        }
        student.completeCourse(average);
    }
}
