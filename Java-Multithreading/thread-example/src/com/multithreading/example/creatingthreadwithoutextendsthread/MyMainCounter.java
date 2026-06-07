package com.multithreading.example.creatingthreadwithoutextendsthread;

public class MyMainCounter {

    static void main(String[] args) {

        MyCounter counter1 = new MyCounter(1);
        MyCounter counter2 = new MyCounter(2);

        long startTime = System.currentTimeMillis();

        counter1.countMe();
        System.out.println("\n=================================\n");
        counter2.countMe();

        long endTime = System.currentTimeMillis();
        System.out.println("\nTotal execution time: " + (endTime - startTime));
    }
}
