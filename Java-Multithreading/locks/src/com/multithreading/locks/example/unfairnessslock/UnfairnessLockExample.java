package com.multithreading.locks.example.unfairnessslock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UnfairnessLockExample {

    private final Lock unfairlock = new ReentrantLock();

    public void accessResource() {
        unfairlock.lock();

        try {
            System.out.println(Thread.currentThread().getName() + " : acquired the lock");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.println(Thread.currentThread().getName() + " : released the lock");
            unfairlock.unlock();
        }
    }
}
