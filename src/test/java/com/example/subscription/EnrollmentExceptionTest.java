package com.example.subscription;

import com.example.subscription.domain.EnrollmentException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EnrollmentExceptionTest {

    @Test
    void shouldCreateExceptionAndStoreCodeAndMessage() {
        // Arrange
        String expectedCode = "COURSE_FULL";
        String expectedMessage = "O curso já está com a capacidade máxima.";

        // Act
        EnrollmentException exception = new EnrollmentException(expectedCode, expectedMessage);

        // Assert
        assertEquals(expectedCode, exception.getCode());
        assertEquals(expectedMessage, exception.getMessage());
    }
}