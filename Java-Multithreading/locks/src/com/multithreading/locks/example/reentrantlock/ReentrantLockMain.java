package com.multithreading.locks.example.reentrantlock;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockMain {
    public static void main(String[] args) {

        ReentrantLockExample example = new ReentrantLockExample();
        example.outerMethod();

    }
}
