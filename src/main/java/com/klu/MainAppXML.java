package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainAppXML {
    public static void main(String[] args) {
        // Load the Spring container using XML configuration
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        System.out.println("--- Loading Beans from XML Configuration ---");
        
        // Retrieve bean configured via Constructor Injection
        Student studentConstr = (Student) context.getBean("studentConstructor");
        System.out.println("Constructor Injected Bean: " + studentConstr.toString());

        // Retrieve bean configured via Setter Injection
        Student studentSetter = (Student) context.getBean("studentSetter");
        System.out.println("Setter Injected Bean: " + studentSetter.toString());
    }
}
