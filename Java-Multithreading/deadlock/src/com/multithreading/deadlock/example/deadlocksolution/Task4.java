package com.multithreading.deadlock.example.deadlocksolution;

public class Task4 implements Runnable {

    private final Pens pens;
    private final Papers papers;

    public Task4(Pens pens, Papers papers) {
        this.pens = pens;
        this.papers = papers;
    }

    @Override
    public void run() {
        synchronized (pens) {
            // thread-2 locks papers and tries to lock pens
            papers.writeWithPaperAndPen(pens);
        }
    }
}
