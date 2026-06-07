package com.multithreading.locks.example.readwritelock;

public class ReadWriteMain {

    static void main(String[] args) {

        ReadWriteCounter counter = new ReadWriteCounter();

//        Runnable readTask = new Runnable() {
//            @Override
//            public void run() {
//                for (int i = 0; i < 10; i++) {
//                    System.out.println(Thread.currentThread().getName() + " read : " + counter.getCount());
//                }
//            }
//        };

        // Anonymous new Runnable() can be replaced with lambda
        Runnable readTask = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println(Thread.currentThread().getName() + " read : " + counter.getCount());
            }
        };

//        Runnable writeTask = new Runnable() {
//            @Override
//            public void run() {
//                for (int i = 0; i < 10; i++) {
//                    counter.increment();
//                    System.out.println(Thread.currentThread().getName() + " incremented");
//                }
//            }
//        };

        // Anonymous new Runnable() can be replaced with lambda
        Runnable writeTask = () -> {
            for (int i = 0; i < 10; i++) {
                counter.increment();
                System.out.println(Thread.currentThread().getName() + " incremented");
            }
        };

        Thread writeThread = new Thread(writeTask);
        Thread readThread1 = new Thread(readTask);
        Thread readThread2 = new Thread(readTask);

        writeThread.start();
        readThread1.start();
        readThread2.start();

        try {
            writeThread.join();
            readThread1.join();
            readThread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Final count : " + counter.getCount());
    }
}
