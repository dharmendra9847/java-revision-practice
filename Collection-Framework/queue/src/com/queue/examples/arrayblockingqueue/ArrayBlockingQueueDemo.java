package com.queue.examples.arrayblockingqueue;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class ArrayBlockingQueueDemo {

    public static void main(String[] args) {

        Queue<Integer> queue = new ArrayBlockingQueue<>(2);
        queue.add(2);
        queue.offer(3);
        //queue.add(1); // throws exception
        queue.offer(4);

        System.out.println(queue);
    }
}
