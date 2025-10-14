package com.example.subscription.bdd.steps;

import com.example.subscription.bdd.World;
import com.example.subscription.domain.Student;
import com.example.subscription.service.GamificationService;
import io.cucumber.java.en.*;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class GamificationSteps {

    @Autowired
    private World world;

    @Autowired
    private GamificationService service;

    @Given("a student named {string} with {int} initial credits")
    public void a_student_named_with_initial_credits(String name, Integer initialCredits) {
        world.student = new Student(name);
        world.student.addCredits(initialCredits);
    }

    @When("the student finishes a course with an average of {double}")
    public void the_student_finishes_a_course_with_an_average_of(Double average) {
        service.completeCourseWithGamification(world.student, average);
    }

    @When("the student tries to finish a course with the invalid average {double}")
    public void the_student_tries_to_finish_a_course_with_the_invalid_average(Double invalidAverage) {
        try {
            service.completeCourseWithGamification(world.student, invalidAverage);
        } catch (IllegalArgumentException e) {
            world.error = e;
        }
    }

    @Then("the student should have {int} completed course")
    public void the_student_should_have_completed_course(Integer expectedCourses) {
        assertEquals(expectedCourses, world.student.getCompletedCourses());
    }

    @Then("the student's credit balance should be {int}")
    public void the_students_credit_balance_should_be(Integer expectedCredits) {
        assertEquals(expectedCredits, world.student.getCredits());
    }

    @Then("the system should throw an exception with the message {string}")
    public void the_system_should_throw_an_exception_with_the_message(String expectedMessage) {
        assertNotNull(world.error, "An exception was expected but not thrown.");
        assertEquals(expectedMessage, world.error.getMessage());
    }
}
