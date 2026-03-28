package com.example.staticdemo;

public class Car {

    static String showroomName;   // static variable
    String modelName;             // instance variable
    int price;

    void displayDetails() {
        System.out.println("Showroom Name : " + showroomName);
        System.out.println("Car Model : " + modelName);
        System.out.println("Car Price : " + price);
        System.out.println("-------------------------");
    }
}