package com.multithreading.threadmethods;

public class MainThread {
    public static void main(String[] args) {

        System.out.println("main thread started");

        MyThread myThread = new MyThread("Dharm");
        myThread.start();

        myThread.setDaemon(true);
        myThread.start();

        MyThread low = new MyThread("Low Priority Thread : ");
        MyThread min = new MyThread("Min Priority Thread : ");
        MyThread max = new MyThread("Max Priority Thread : ");

        low.setPriority(Thread.MIN_PRIORITY);
        min.setPriority(Thread.MIN_PRIORITY);
        max.setPriority(Thread.MAX_PRIORITY);

        low.start();
        min.start();
        max.start();

        System.out.println("main thread terminated");
    }
}
