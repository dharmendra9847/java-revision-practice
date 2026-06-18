package com.queue.examples.BlockingQueue;

import java.util.Comparator;
import java.util.concurrent.*;

public class BlockingQueueDemo {

    public static void main(String[] args) {

        // thread-safe queue
        // wait for queue to become non-empty / wait for space
        // simplify concurrency problem like producer-consumer
        // standard queue --> immediately
                // empty --> remove (no waiting)
                // full --> add (no waiting)
        // Blocking queue
                // put --> Blocks if the queue is full until space becomes available
                // take --> Blocks if the queue is empty until an element becomes available
                // offer --> Waits for space to become available, up to the specified timeout

        BlockingQueue<Integer> blockingQueue = new ArrayBlockingQueue<>(5);
        // A bound, blocking queue backed by circular array
        // low memory overhead
        // uses a single lock for n=both enqueue and dequeue operations
        // more threads --> problem

        Thread producer = new Thread(new Producer(blockingQueue));
        Thread consumer = new Thread(new Consumer(blockingQueue));

        //producer.start();
        //consumer.start();

        BlockingQueue<Integer> blockingQueue2 = new LinkedBlockingQueue<>();
        // optionally bounded backed by LinkedList
        // Uses two separate locks for enqueue and dequeue operations
        // Higher concurrency between producers and consumers

        BlockingQueue<String> blockingQueue3 = new PriorityBlockingQueue<>(11, Comparator.reverseOrder());
        // Unbounded
        // Binary Heap as array and can grow dynamically
        // Head is based on their natural ordering or a provided Comparator like PriorityQueue
        // put won't block

        blockingQueue3.add("Apple");
        blockingQueue3.add("Banana");
        blockingQueue3.add("Pear");
        blockingQueue3.add("Orange");
        blockingQueue3.add("Watermelon");
        blockingQueue3.add("Pineapple");

        System.out.println(blockingQueue3);

        BlockingQueue<Integer> blockingQueue4 = new SynchronousQueue<>();
        // each insert operation must wait for a corresponding remove operation by another thread and vice versa.
        // it can't store elements, capacity of at most one element

    }
}
