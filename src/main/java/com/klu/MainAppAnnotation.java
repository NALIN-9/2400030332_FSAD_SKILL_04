package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAppAnnotation {
    public static void main(String[] args) {
        // Load the Spring container using Annotation configuration
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("--- Loading Beans from Annotation Configuration ---");
        
        // Retrieve bean configured via Constructor Injection
        Student studentConstr = (Student) context.getBean("studentConstructorConfig");
        System.out.println("Constructor Injected Bean: " + studentConstr.toString());

        // Retrieve bean configured via Setter Injection
        Student studentSetter = (Student) context.getBean("studentSetterConfig");
        System.out.println("Setter Injected Bean: " + studentSetter.toString());
    }
}
