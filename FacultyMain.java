package com.example.staticdemo;

public class FacultyMain {
    public static void main(String[] args) {

        Faculty.universityName = "Stanford University";

        Faculty f1 = new Faculty();
        f1.facultyName = "Dr. Robert Brown";
        f1.department = "Computer Science";

        Faculty f2 = new Faculty();
        f2.facultyName = "Dr. Lisa Green";
        f2.department = "Physics";

        f1.showFacultyDetails();
        f2.showFacultyDetails();
    }
}