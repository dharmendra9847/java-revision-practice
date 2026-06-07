package com.multithreading.example.countdownlatch;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchMain {

    static void main(String[] args) {

//        CountDownLatch countDownLatch = new CountDownLatch(4);
//        CountDownLatch countDownLatch = new CountDownLatch(2);
        CountDownLatch countDownLatch = new CountDownLatch(5);

        CountDownLatchSome count = new CountDownLatchSome(countDownLatch);

        Thread thread1 = new Thread(count, "Ramu");
        Thread thread2 = new Thread(count, "Shyam");
        Thread thread3 = new Thread(count, "Babita");
        Thread thread4 = new Thread(count, "Geeta");

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();

        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Thread Stopped :  " + Thread.currentThread().getName());
    }
}
