package com.example.staticdemo;

public class CarMain {
    public static void main(String[] args) {

        Car.showroomName = "Elite Motors";

        Car c1 = new Car();
        c1.modelName = "Tesla Model S";
        c1.price = 80000;

        Car c2 = new Car();
        c2.modelName = "BMW X5";
        c2.price = 75000;

        c1.displayDetails();
        c2.displayDetails();
    }
}