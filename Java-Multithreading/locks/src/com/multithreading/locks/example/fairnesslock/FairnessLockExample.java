package com.multithreading.locks.example.fairnesslock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FairnessLockExample {

    private final Lock fairnessLock = new ReentrantLock(true);

    public void accessResources(){
        fairnessLock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " : Accessing resources");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.println(Thread.currentThread().getName() + " : Releasing resources");
            fairnessLock.unlock();
        }
    }
}
