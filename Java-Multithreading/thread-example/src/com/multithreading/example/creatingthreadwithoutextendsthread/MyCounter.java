package com.multithreading.example.creatingthreadwithoutextendsthread;

import static java.lang.Thread.sleep;

public class MyCounter {
    private int threadCounter;

    public MyCounter(int threadCounter) {
        this.threadCounter = threadCounter;
    }

    public void countMe() {
        for (int i = 0; i < 10; i++) {
            try {
                sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Thread no: " + threadCounter +
                    " and iteration no: " + i);
        }
    }
}
