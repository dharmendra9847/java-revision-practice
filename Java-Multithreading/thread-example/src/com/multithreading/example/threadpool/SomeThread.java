package com.multithreading.example.threadpool;

public class SomeThread extends Thread {

    private String name;

    public SomeThread(String name) {
        super(name);
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(
                Thread.currentThread().getName()
                        + " is executing task for "
                        + name
        );
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(name + " task completed.");
    }
}
