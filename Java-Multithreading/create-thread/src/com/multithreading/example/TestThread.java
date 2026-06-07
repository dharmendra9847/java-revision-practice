package com.multithreading.example;

public class TestThread {

    static void main() {

        // FIRST WAY TO CREATE THREAD
        World world = new World();
        world.start();

        // SECOND WAY TO CREATE THREAD
        TestRunnable runnable = new TestRunnable();
        Thread thread1 = new Thread(runnable);
        thread1.start();

        for (int i = 0; i < 10000; i++) {
            System.out.println(Thread.currentThread().getName() + " : Hello!");
        }
    }
}
