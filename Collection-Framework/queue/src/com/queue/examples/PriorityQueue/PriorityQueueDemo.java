package com.queue.examples.PriorityQueue;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

    public static void main(String[] args) throws InterruptedException {

        // Part of the Queue interface
        // Orders elements based on their natural ordering (for primitive lowest first)
        // Custom comparator for customized ordering
        // Does not allow null element

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.add(15);
        queue.add(10);
        queue.add(30);
        queue.add(5);
        System.out.println("Queue : " + queue);
//        System.out.println("Remove : " + queue.remove());
//        System.out.println("Peek : " + queue.peek());

        while (!queue.isEmpty()) {
            Thread.sleep(1000);
            System.out.println("Removed : " + queue.poll());
        }

        System.out.println(queue.size());
        System.out.println(queue.isEmpty());
        System.out.println(queue);

        // Internal working of PriorityQueue
        // PriorityQueue is implemented as a min-heap by default (for natural ordering)

    }
}
