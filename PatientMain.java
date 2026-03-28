package com.example.staticdemo;

public class PatientMain {
    public static void main(String[] args) {

        Patient.hospitalName = "City Care Hospital";

        Patient p1 = new Patient();
        p1.patientName = "John Doe";
        p1.age = 45;

        Patient p2 = new Patient();
        p2.patientName = "Emma Watson";
        p2.age = 30;

        p1.printDetails();
        p2.printDetails();
    }
}