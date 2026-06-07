package com.multithreading.example.synchronizedkeyword;

public class MyThread extends Thread {

    private Counter counter;

    public MyThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
//        for (int i = 0; i < 10000; i++) {
//            counter.increment();
//        }
        for (int i = 0; i < 10000; i++) {
            counter.decrement();
        }
    }
}
