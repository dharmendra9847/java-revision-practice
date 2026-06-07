package com.multithreading.example.creatingthreadwithextendsthread;

import static java.lang.Thread.sleep;

public class MyThreadMainCounter {

    static void main(String[] args) {

        MyThreadCounter counter1 = new MyThreadCounter(1);
        MyThreadCounter counter2 = new MyThreadCounter(2);
        MyThreadCounter counter3 = new MyThreadCounter(3);

        long startTime = System.currentTimeMillis();

        counter1.start();
        System.out.println("\n=================================\n");
        counter2.start();
        System.out.println("\n=================================\n");
        counter3.start();

        try {
            sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        long endTime = System.currentTimeMillis();
        System.out.println("\nTotal execution time: " + (endTime - startTime));
    }
}
