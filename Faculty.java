package com.example.staticdemo;

public class Faculty {

    static String universityName;
    String facultyName;
    String department;

    void showFacultyDetails() {
        System.out.println("University Name : " + universityName);
        System.out.println("Faculty Name : " + facultyName);
        System.out.println("Department : " + department);
        System.out.println("-------------------------");
    }
}