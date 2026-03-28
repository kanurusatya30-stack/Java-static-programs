package com.example.staticdemo;

public class Book {

    static String libraryName;
    String title;
    String author;

    void displayInfo() {
        System.out.println("Library Name : " + libraryName);
        System.out.println("Book Title : " + title);
        System.out.println("Book Author : " + author);
        System.out.println("-------------------------");
    }
}