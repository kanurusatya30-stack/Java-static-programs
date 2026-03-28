package com.example.staticdemo;

public class MobileMain {
    public static void main(String[] args) {

        Mobile.storeName = "Tech World";

        Mobile m1 = new Mobile();
        m1.brand = "Apple";
        m1.price = 1200;

        Mobile m2 = new Mobile();
        m2.brand = "Samsung";
        m2.price = 900;

        m1.showDetails();
        m2.showDetails();
    }
}