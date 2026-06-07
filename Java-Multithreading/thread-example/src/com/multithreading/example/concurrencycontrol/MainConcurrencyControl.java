package com.multithreading.example.concurrencycontrol;

public class MainConcurrencyControl {

    public static int counter1 = 0;
    public static int counter2 = 0;

    static void main() {

        new Thread(()->{
            int counter = 0;
            for (int i = 0; i < 1000; i++) {
                counter++;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println(Thread.currentThread().getName() +
                    " : " + counter);
        }, "Raju").start();

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                counter1++;
            }
        }, "Counter1");
        t1.start();

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                counter2++;
            }
        }, "Counter2");
        t2.start();

        new Thread(() -> {
            try {
                t1.join();
                t2.join();
            }  catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("counter1: " + counter1);
            System.out.println("counter2: " + counter2);
        }, "Counter3").start();

        System.out.println("Thread stopped: " +
        Thread.currentThread().getName());
    }
}
