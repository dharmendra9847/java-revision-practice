package com.multithreading.example.creatingthreadwithextendsthread;

public class MyThreadCounter extends Thread {
    private int threadCounter;

    public MyThreadCounter(int threadCounter) {
        this.threadCounter = threadCounter;
    }

    @Override
    public void run() {
        countMe();
    }

    public void countMe() {
        for (int i = 0; i < 10; i++) {
            try {
                sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Thread no: " + threadCounter +
                    " and iteration no: " + i);
        }
    }
}
