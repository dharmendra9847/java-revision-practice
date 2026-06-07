package com.multithreading.deadlock.example.deadlocksolution;

public class Pens {

    public synchronized void writeWithPenAndPaper(Papers papers) {
        System.out.println(Thread.currentThread().getName() +
                " is using pen " + this +
                " and trying to use papers " + this);
        papers.finishedWriting();
    }

    public synchronized void finishedWriting() {
        System.out.println(Thread.currentThread().getName() +
                " is using pen, finished writing " + this);
    }
}
