package com.multithreading.threadlifecycle.example;

public class MainThread {

    public static void main(String[] args) {

        // 1. NEW
        MyThread thread = new MyThread();
        System.out.println("MyThread State : " + thread.getState());

        // 2. RUNNABLE
        thread.start();
        System.out.println("MyThread State : " + thread.getState());

        // 4. WAITING / BLOCKED / TIMED_WAITING
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("MyThread State : " + thread.getState());

        // 5. TERMINATED
        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("MyThread State : " + thread.getState());
    }
}
