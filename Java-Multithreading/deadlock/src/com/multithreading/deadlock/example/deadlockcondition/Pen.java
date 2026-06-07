package com.multithreading.deadlock.example.deadlockcondition;

public class Pen {

    public synchronized void writeWithPenAndPaper(Paper paper) {
        System.out.println(Thread.currentThread().getName() +
                " is using pen " + this +
                " and trying acquire paper " + this);
        paper.finishedWriting();
    }

    public synchronized void finishedWriting() {
        System.out.println(Thread.currentThread().getName() +
                " is using pen, finished writing " + this);
    }
}
