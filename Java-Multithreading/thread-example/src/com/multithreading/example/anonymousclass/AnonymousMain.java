package com.multithreading.example.anonymousclass;

import java.util.Random;

public class AnonymousMain {

    static void main(String[] args) {

//        Thread thread1 = new Thread(new Runnable(){
//            @Override
//            public void run(){
//                for (int i = 0; i < 10; i++) {
//                    try {
//                        Random random = new Random();
//                        Thread.sleep(random.nextInt(1000));
//                    } catch (InterruptedException e) {
//                        Thread.currentThread().interrupt();
//                    }
//                    System.out.println(i);
//                }
//            }
//        });
//        thread1.start();

        // Anonymous new Runnable() can be replaced with lambda
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    Random random = new Random();
                    Thread.sleep(random.nextInt(1000));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println(i);
            }
        });
        thread1.start();
    }
}
