package com.multithreading.example.blockingqueue;

import java.util.concurrent.ArrayBlockingQueue;

public class BlockingQueueMain {

    public static int count = 1;

    public static void main(String[] args) {

        ArrayBlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);

        Thread t1 = new Thread(new ProducerBlockingQueue(queue));
        t1.start();

        Thread t2 = new Thread(new ConsumerBlockingQueue(queue));
        t2.start();
    }
}
