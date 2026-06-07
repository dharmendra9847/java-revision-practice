package com.multithreading.example.synchronizedkeyword;

public class Counter {

    private int count = 0;

    // Method Level Lock
//    public synchronized void increment() {
//        count++;
//    }

    public void decrement() {
        // Block Level Lock
        synchronized (this) {
            count--;
        }
    }

    public int getCount() {
        return count;
    }
}

