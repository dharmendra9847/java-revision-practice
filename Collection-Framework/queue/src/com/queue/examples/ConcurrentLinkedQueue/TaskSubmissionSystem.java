package com.queue.examples.ConcurrentLinkedQueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class TaskSubmissionSystem {

//    private static BlockingQueue<String> queue = new LinkedBlockingQueue<String>();
//
//    static void main(String[] args) {
//
//        Thread producer = new Thread(() -> {
//            while (true) {
//                try {
//                    queue.put("Task "  + System.currentTimeMillis()); // Adds task (will use locks internally)
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                }
//            }
//        });
//
//        Thread consumer = new Thread(() -> {
//            while (true) {
//                try {
//                    String task = queue.take(); // Takes task (will use locks internally)
//                    System.out.println("Processing: " + task);
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                }
//            }
//        });
//
//        producer.start();
//        consumer.start();
//    }

    private static final ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();

    static void main(String[] args) {

        Thread producer = new Thread(() -> {
            while (true) {
                try {
                    queue.add("Task "  + System.currentTimeMillis());
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread consumer = new Thread(() -> {
            while (true) {
                try {
                    String task = queue.poll();
                    System.out.println("Processing: " + task);
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        producer.start();
        consumer.start();
    }
}
