package com.multithreading.example.createbyrunnable;

import java.util.Random;

public class RunnableCounter implements Runnable {
    private final int threadCounter;

    public RunnableCounter(int threadCounter) {
        this.threadCounter = threadCounter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                Random random = new Random();
                Thread.sleep(random.nextInt(1000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Thread no: " + threadCounter +
                    " and iteration no: " + i);
        }
    }
}
