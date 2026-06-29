package com.java8.features.example.threadusinglambdaexpression;

public class ThreadDemo {

    public static void main(String[] args) {

//        MyThread myThread = new MyThread();
//
//        Thread thread = new Thread(myThread);
//        thread.run();
//        for (int i = 0; i < 10; i++) {
//            System.out.println("Bye: " + i);
//        }

//        Runnable runnable = new Runnable() {
//            @Override
//            public void run() {
//                for (int i = 0; i < 10; i++) {
//                    System.out.println("Hello: " + i);
//                }
//            }
//        };

        Runnable runnable = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("Hello: " + i);
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();
    }
}
