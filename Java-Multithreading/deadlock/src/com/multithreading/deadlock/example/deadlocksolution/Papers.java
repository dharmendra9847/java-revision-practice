package com.multithreading.deadlock.example.deadlocksolution;

public class Papers {

    public synchronized void writeWithPaperAndPen(Pens pens) {
        System.out.println(Thread.currentThread().getName() +
                " is using paper " + this +
                " and trying to use pens " + this);
        pens.finishedWriting();
    }

    public synchronized void finishedWriting() {
        System.out.println(Thread.currentThread().getName() +
                " is using paper, finished writing " + this);
    }
}
