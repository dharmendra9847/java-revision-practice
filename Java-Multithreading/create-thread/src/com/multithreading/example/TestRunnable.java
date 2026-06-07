package com.multithreading.example;

public class TestRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            System.out.println(Thread.currentThread().getName() + " : Run!");
        }
    }
}
