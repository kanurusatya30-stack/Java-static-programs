package com.example.staticdemo;

public class Mobile {

    static String storeName;
    String brand;
    int price;

    void showDetails() {
        System.out.println("Store Name : " + storeName);
        System.out.println("Mobile Brand : " + brand);
        System.out.println("Mobile Price : " + price);
        System.out.println("-------------------------");
    }
}