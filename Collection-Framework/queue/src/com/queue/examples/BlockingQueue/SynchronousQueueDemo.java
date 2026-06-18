package com.queue.examples.BlockingQueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;

public class SynchronousQueueDemo {

    public static void main(String[] args) throws InterruptedException {

        BlockingQueue<String> queue = new SynchronousQueue<>();

        Thread producer = new Thread(() -> {
            try {
                System.out.println("Producer is waiting to transfer...");
                queue.put("Hello from producer!");
                System.out.println("Producer has transfer the message...");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Producer has interrupted");
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                System.out.println("Consumer is waiting to receive message...");
                String message = queue.take();
                System.out.println("Consumer received :  " + message);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer has interrupted");
            }
        });

        producer.start();
        consumer.start();
    }
}
