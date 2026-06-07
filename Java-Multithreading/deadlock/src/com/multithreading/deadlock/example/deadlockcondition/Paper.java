package com.multithreading.deadlock.example.deadlockcondition;

public class Paper {

    public synchronized void writeWithPaperAndPen(Pen pen) {
        System.out.println(Thread.currentThread().getName() +
                " is using paper " + this +
                " and trying acquire pen " + this);
        pen.finishedWriting();
    }

    public synchronized void finishedWriting() {
        System.out.println(Thread.currentThread().getName() +
                " is using paper, finished reading " + this);
    }
}
