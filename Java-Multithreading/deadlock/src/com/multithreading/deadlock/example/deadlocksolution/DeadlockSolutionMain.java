package com.multithreading.deadlock.example.deadlocksolution;

public class DeadlockSolutionMain {

    public static void main(String[] args) {

        Pens pens = new Pens();
        Papers papers = new Papers();

        Thread thread1 = new Thread(new Task3(pens, papers), "thread1");
        Thread thread2 = new Thread(new Task4(pens, papers), "thread2");

        thread1.start();
        thread2.start();
    }
}
