package com.example.subscription.bdd;

import com.example.subscription.domain.Student;
import io.cucumber.spring.ScenarioScope;
import org.springframework.stereotype.Component;

@Component
@ScenarioScope
public class World {
    public Student student;
    public Exception error;
}
