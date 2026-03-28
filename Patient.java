package com.example.staticdemo;

public class Patient {

    static String hospitalName;
    String patientName;
    int age;

    void printDetails() {
        System.out.println("Hospital Name : " + hospitalName);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Patient Age : " + age);
        System.out.println("-------------------------");
    }
}