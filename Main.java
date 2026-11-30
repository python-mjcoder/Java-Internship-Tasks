package com.firstTen;


class Student {

    // Encapsulation - Private variables
    private int id;
    private String name;
    private String course;

    // Parameterized Constructor
    Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    // Student method
    public void displayStudent() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Course: " + course);
    }
}

// Inheritance - Employee extends Student
class Employee extends Student {

    private double salary;
    private String department;

    // Employee Constructor
    Employee(int id, String name, String course,
             double salary, String department) {

        super(id, name, course);
        this.salary = salary;
        this.department = department;
    }

    // Employee method
    public void displayEmployee() {
        displayStudent();
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}

public class Main {

    public static void main(String[] args) {

        // Student object
        Student s1 = new Student(101, "Rahul", "Computer Engineering");

        System.out.println("----- STUDENT DETAILS -----");
        s1.displayStudent();

        // Employee object
        Employee e1 = new Employee(
            201, "ganesh", "Computer Engineering",
            30000, "IT"
        );

        System.out.println("\n----- EMPLOYEE DETAILS -----");
        e1.displayEmployee();
    }
}
