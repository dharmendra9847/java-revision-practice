package com.multithreading.deadlock.example.deadlocksolution;

public class Task3 implements Runnable {

    private final Pens pens;
    private final Papers papers;

    public Task3(Pens pens, Papers papers) {
        this.pens = pens;
        this.papers = papers;
    }

    @Override
    public void run() {
        // thread-1 locks pens and tries to lock papers
        pens.writeWithPenAndPaper(papers);
    }
}
