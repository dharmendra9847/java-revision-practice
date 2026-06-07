package com.multithreading.example.withoutsynchronization;

public class MainSynchronization {

    public static int counter = 0;

    public static void main(String[] args) {

        new Thread(()->{
            for (int i = 0; i < 100000; i++) {
                MainSynchronization.counter++;
            }
            System.out.println("The loop in thread-1 is over");
        }).start();

        new Thread(()->{
            for (int i = 0; i < 100000; i++) {
                MainSynchronization.counter++;
            }
            System.out.println("The loop in thread-2 is over");
        }).start();

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(counter);
    }
}
