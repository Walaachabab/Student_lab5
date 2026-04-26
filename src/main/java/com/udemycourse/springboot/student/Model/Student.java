package com.udemycourse.springboot.student.Model;


import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Student {
    private int id;
    private String name;
    private int age;
    private String degree;
    private double gpa;
}
