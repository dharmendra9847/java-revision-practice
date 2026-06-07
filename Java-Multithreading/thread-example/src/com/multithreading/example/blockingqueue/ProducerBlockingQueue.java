package com.multithreading.example.blockingqueue;

import java.util.concurrent.ArrayBlockingQueue;

public class ProducerBlockingQueue implements Runnable {

    private ArrayBlockingQueue<Integer> queue;

    public ProducerBlockingQueue(ArrayBlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000);
                queue.put(BlockingQueueMain.count);
                System.out.println("Value added in the queue: " + BlockingQueueMain.count);
                BlockingQueueMain.count++;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
