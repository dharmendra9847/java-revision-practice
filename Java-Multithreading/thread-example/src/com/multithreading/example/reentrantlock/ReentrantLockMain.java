package com.multithreading.example.reentrantlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockMain {

    public static int counter = 0;

    static Lock lock = new ReentrantLock();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            lock.lock();
            try {
                for (int i = 0; i < 100000; i++) {
                    ReentrantLockMain.counter++;
                }
            } finally {
                lock.unlock();
            }
        }, "Ramu");

        Thread t2 = new Thread(() -> {
            lock.lock();
            try {
                for (int i = 0; i < 100000; i++) {
                    ReentrantLockMain.counter++;
                }
            } finally {
                lock.unlock();
            }
        }, "Shyam");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Counter: " + ReentrantLockMain.counter);
    }
}
