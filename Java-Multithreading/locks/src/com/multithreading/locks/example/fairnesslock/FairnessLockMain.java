package com.multithreading.locks.example.fairnesslock;

public class FairnessLockMain {

    public static void main(String[] args) {

        FairnessLockExample example = new FairnessLockExample();

        Runnable task = example::accessResources;

        Thread t1 = new Thread(task, "Alice");
        Thread t2 = new Thread(task, "Charlie");
        Thread t3 = new Thread(task, "Burak");

        try {
            t1.start();
            Thread.sleep(50);

            t2.start();
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        t3.start();
    }
}
