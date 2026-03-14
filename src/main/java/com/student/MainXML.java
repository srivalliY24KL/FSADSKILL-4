package com.student;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainXML {
    public static void main(String[] args) {

        ApplicationContext context =
            new ClassPathXmlApplicationContext("applicationContext.xml");

        System.out.println("=== XML Configuration ===");

        Student s1 = (Student) context.getBean("studentConstructor");
        System.out.println("Constructor Injection : " + s1);

        Student s2 = (Student) context.getBean("studentSetter");
        System.out.println("Setter Injection      : " + s2);

        ((ClassPathXmlApplicationContext) context).close();
    }
}
