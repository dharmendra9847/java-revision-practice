package com.multithreading.example.blockingqueue;

import java.util.concurrent.ArrayBlockingQueue;

public class ConsumerBlockingQueue implements Runnable {

    private ArrayBlockingQueue<Integer> queue;

    public ConsumerBlockingQueue(ArrayBlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(500);
                queue.take();
                System.out.println("Value removed from the queue: " + BlockingQueueMain.count);
                BlockingQueueMain.count--;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
