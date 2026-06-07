package com.multithreading.example.createbyrunnable;

import static java.lang.Thread.sleep;

public class RunnableMain {

    static void main(String[] args) {

        RunnableCounter counter1 = new RunnableCounter(1);
        RunnableCounter counter2 = new RunnableCounter(2);
        RunnableCounter counter3 = new RunnableCounter(3);

        Thread thread1 = new Thread(counter1);
        Thread thread2 = new Thread(counter2);
        Thread thread3 = new Thread(counter3);

        thread1.start();
        System.out.println("\n=================================\n");
        thread2.start();
        System.out.println("\n=================================\n");
        thread3.start();

    }
}
