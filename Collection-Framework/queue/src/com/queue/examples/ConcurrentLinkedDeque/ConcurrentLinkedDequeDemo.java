package com.queue.examples.ConcurrentLinkedDeque;

import java.util.concurrent.ConcurrentLinkedDeque;

public class ConcurrentLinkedDequeDemo {

    public static void main(String[] args) {

        // non-blocking, thread-safe double-ended queue
        // CAS --> (Compare and swap)

        ConcurrentLinkedDeque<String> deque = new ConcurrentLinkedDeque<>();
        deque.add("Alice");
        deque.addFirst("Dave");
        deque.addLast("Peter");

        System.out.println(deque);

        String first = deque.removeFirst();
        System.out.println(first);

        String last = deque.removeLast();
        System.out.println(last);
    }
}
