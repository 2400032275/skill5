package com.klu.skill5.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.klu.skill5.model.Student;

@Configuration
@ComponentScan(basePackages = "com.klu.skill5")
public class MainApp {

    @Bean
    public Student student1() {
        Student s = new Student();
        s.setId(1);
        s.setName("Prasanna");
        s.setGender("Female");
        return s;
    }

    @Bean
    public Student student2() {
        Student s = new Student();
        s.setId(2);
        s.setName("Nani");
        s.setGender("Male");
        return s;
    }

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(MainApp.class);

        Student s1 = (Student) context.getBean("student1");
        Student s2 = (Student) context.getBean("student2");

        s1.displayStudent();
        System.out.println();

        s2.displayStudent();
    }
}