package com.multithreading.example.countdownlatch;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchSome extends Thread {

    private CountDownLatch countDownLatch;

    public CountDownLatchSome(CountDownLatch countDownLatch) {
        this.countDownLatch = countDownLatch;
    }

    @Override
    public void run() {
        System.out.println("\nStarted Thread: " + Thread.currentThread().getName());
        System.out.println("Ended Thread: " + Thread.currentThread().getName());
        System.out.println("\n********************************\n");
        countDownLatch.countDown();
    }
}
