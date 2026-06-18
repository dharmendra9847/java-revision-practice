package com.queue.examples.deque;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class DequeDemo {

    public static void main(String[] args) {

        // double-ended queue
        // allows insertion and removal of both ends
        // versatile than regular queues and stacks because they support all the operations of both

        /*
            INSERTION METHODS

            addFirst(E e): Inserts the specified element at the front
            addLast(E e): Inserts the specified element at the end
            offerFirst(E e): Inserts the specified element at the front if possible
            offerLast(E e): Inserts the specified element at the end if possible

        */

        /*
            REMOVAL METHODS

            removeFirst(): Retrieves and removes the first element, or throws exception if empty
            removeLast(): Retrieves and removes the last element, or throws exception if empty
            pollFirst(): Retrieves and removes the first element, or return null if empty
            pollLast(): Retrieves and removes the last element, or return null if empty

        */

        /*
            EXAMINATION METHODS

            getFirst(): Retrieves, but does not remove, the first element, or throws exception if empty
            getLast(): Retrieves, but does not remove, the last element, or throws exception if empty
            peekFirst(): Retrieves, but does not remove, the first element, or return null if empty
            peekLast(): Retrieves, but does not remove, the last element, or return null if empty

        */

        /*
            STACK METHODS

            push(E e): Adds an element at the front (equivalent to addFirst(E e)
            pop(E e): Removes and returns the first element (equivalent to removeFirst())

        */


        // faster iteration, contiguous memory allocation, low memory, no null allowed
        // circular, head and tail
        // no need to shift elements, just shift head and tail
        Deque<Integer> deque1 = new ArrayDeque<>();
        deque1.addFirst(10);
        deque1.addLast(20);
        deque1.addFirst(5);
        deque1.addLast(25);
        // 5, 10, 20, 25

        System.out.println(deque1);
        System.out.println("First Element: " + deque1.getFirst()); // Output 5
        System.out.println("Last Element: " + deque1.getLast()); // Output 25

        deque1.removeFirst(); // Remove 5
        deque1.pollLast(); // Remove 25
        // Current Deque: [10, 20]

        System.out.println(deque1);

        // for insertion, deletion somewhere in middle
        Deque<Integer> deque2 = new LinkedList<>();
    }
}
