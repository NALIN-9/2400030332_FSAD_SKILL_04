package com.klu;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean(name = "studentConstructorConfig")
    public Student studentConstructor() {
        // Constructor Injection
        return new Student(201, "Alice", "Mathematics", "Senior");
    }

    @Bean(name = "studentSetterConfig")
    public Student studentSetter() {
        // We use constructor for basic details and setter for others
        Student student = new Student(202, "Bob", null, null);
        student.setCourse("Physics");
        student.setYear("Freshman");
        return student;
    }
}
