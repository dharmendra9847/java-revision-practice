package com.queue.examples;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

    public static void main(String[] args) {

        // LinkedList can act as a Stack
        LinkedList<Integer> listStack = new LinkedList<>();
        listStack.addFirst(93); // push
        listStack.addFirst(45); // push
        listStack.addFirst(25); // push
        listStack.addFirst(61); // push
        listStack.addFirst(17); // push

        listStack.removeFirst(); // pop
        Integer peek = listStack.peek();
        System.out.println("Peek : " + peek);
        System.out.println("listStack : " + listStack);

        // LinkedList can act as a Queue
        LinkedList<Integer> listQueue = new LinkedList<>();
        listQueue.addLast(2); // enqueue
        listQueue.addLast(3); // enqueue
        listQueue.addLast(1); // enqueue
        listQueue.addLast(4); // enqueue

        System.out.println("Size : " + listQueue.size());
        System.out.println("listQueue before remove : " + listQueue);
        Integer removeFirst = listQueue.removeFirst();  // dequeue
        System.out.println("removeFirst : " + removeFirst);
        System.out.println("getFirst : " + listQueue.getFirst()); // peek
        System.out.println("listQueue after remove : " + listQueue);

        // Queue
        Queue<Integer> queue = new LinkedList<>();
//        queue.offer(93);
//        queue.offer(45);
//        queue.offer(25);
//        queue.offer(61);
        queue.offer(17);

//        queue.add(36);
        System.out.println("Peek : " + queue.peek());
        System.out.println("Queue : " + queue);

        System.out.println(queue.remove()); // throws exception if empty
        System.out.println(queue.poll()); // null if empty

        System.out.println(queue.element()); // throws exception if empty
        System.out.println("Peek : " + queue.peek());

    }
}
