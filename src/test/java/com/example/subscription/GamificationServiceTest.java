package com.example.subscription;

import com.example.subscription.domain.Student;
import com.example.subscription.service.GamificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Gamification Service Tests")
class GamificationServiceTest {

    private GamificationService service;
    private Student student;

    @BeforeEach
    void setUp() {
        service = new GamificationService();
        student = new Student("Ana");
        student.addCredits(2);
    }

    @Test
    @DisplayName("Should award credits for an average > 7.0")
    void shouldAwardCredits_When_AverageIsGreaterThanSeven() {
        service.completeCourseWithGamification(student, 7.1);
        assertEquals(1, student.getCompletedCourses());
        assertEquals(5, student.getCredits(), "Should add 3 credits to the initial balance of 2");
    }

    @Test
    @DisplayName("Should NOT award credits for an average == 7.0")
    void shouldNotAwardCredits_When_AverageIsExactlySeven() {
        service.completeCourseWithGamification(student, 7.0);
        assertEquals(1, student.getCompletedCourses());
        assertEquals(2, student.getCredits(), "Credit balance should not change");
    }

    @Test
    @DisplayName("Should NOT award credits for an average < 7.0")
    void shouldNotAwardCredits_When_AverageIsLessThanSeven() {
        service.completeCourseWithGamification(student, 6.9);
        assertEquals(1, student.getCompletedCourses());
        assertEquals(2, student.getCredits(), "Credit balance should not change");
    }

    @ParameterizedTest(name = "Should throw exception for invalid average: {0}")
    @ValueSource(doubles = {-0.1, 10.1, Double.NaN})
    @DisplayName("Should reject averages outside the 0-10 range or NaN")
    void shouldThrowException_When_AverageIsInvalid(double invalidAverage) {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> service.completeCourseWithGamification(student, invalidAverage)
        );
        assertEquals("Average must be a value between 0.0 and 10.0.", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when student is null")
    void shouldThrowException_When_StudentIsNull() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> service.completeCourseWithGamification(null, 8.0)
        );
        assertEquals("Student cannot be null.", exception.getMessage());
    }

    @Test
    @DisplayName("Should return the student's name correctly")
    void shouldReturnStudentNameCorrectly() {
        // The student "Ana" is created in the setUp() method.
        assertEquals("Ana", student.getName(), "The getName() method should return the correct name.");
    }
}

