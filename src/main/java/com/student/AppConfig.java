package com.student;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    // Constructor Injection bean
    @Bean
    public Student studentConstructor() {
        return new Student(201, "Carol", "Cybersecurity", 1);
    }

    // Setter Injection bean
    @Bean
    public Student studentSetter() {
        Student s = new Student(202, "Dan", "placeholder", 0);
        s.setCourse("Machine Learning");
        s.setYear(4);
        return s;
    }
}
