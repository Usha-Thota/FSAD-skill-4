package com.klu.springboot_student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 101;
    private String name = "Ram";

    @Autowired
    private Course course;

    public void display() {
        System.out.println(id);
        System.out.println(name);
        System.out.println(course);
    }
}