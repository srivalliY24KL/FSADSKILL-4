package com.student;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAnnotation {
    public static void main(String[] args) {

        ApplicationContext context =
            new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("=== Annotation Configuration ===");

        Student s1 = context.getBean("studentConstructor", Student.class);
        System.out.println("Constructor Injection : " + s1);

        Student s2 = context.getBean("studentSetter", Student.class);
        System.out.println("Setter Injection      : " + s2);

        ((AnnotationConfigApplicationContext) context).close();
    }
}
