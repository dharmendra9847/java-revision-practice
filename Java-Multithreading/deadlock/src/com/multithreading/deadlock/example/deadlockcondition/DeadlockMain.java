package com.multithreading.deadlock.example.deadlockcondition;

public class DeadlockMain {

    static void main(String[] args) {

        Pen pen = new Pen();
        Paper paper = new Paper();

        Thread thread1 = new Thread(new Task1(pen, paper), "thread1");
        Thread thread2 = new Thread(new Task2(pen, paper), "thread2");

        thread1.start();
        thread2.start();
    }
}
