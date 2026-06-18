package com.set.implementation.example.copyonwritearrayset;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;

public class CopyOnWriteArraySetDemo {

    static void main(String[] args) {

        // Used in Multithreading
        // Thread Safe
        // Co-On-Write Mechanism
        // Not Allows Duplicate Elements
        // Iterators Do Not Reflect Modifications

        CopyOnWriteArraySet<Integer> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        ConcurrentSkipListSet<Integer> concurrentSkipListSet = new ConcurrentSkipListSet<>();

        for (int i = 0; i < 10; i++) {
            copyOnWriteArraySet.add(i);
            concurrentSkipListSet.add(i);
        }

        System.out.println("Initial CopyOnWriteArraySet: " + copyOnWriteArraySet);
        System.out.println("Initial ConcurrentSkipListSet: " + concurrentSkipListSet);

        System.out.println("\nIterating and modifying CopyOnWriteArraySet : ");
        for (Integer i : copyOnWriteArraySet) {
            System.out.println("Reading from CopyOnWriteArraySet : " + i);
            // Attempting to modify the set during iteration
            copyOnWriteArraySet.add(15);
        }

        //System.out.println("Updated CopyOnWriteArraySet: " + copyOnWriteArraySet);

        System.out.println("\nIterating and modifying ConcurrentSkipListSet : ");
        for (Integer i : concurrentSkipListSet) {
            System.out.println("Reading from ConcurrentSkipListSet : " + i);
            // Attempting to modify the set during iteration
//            copyOnWriteArraySet.add(15);
            // ConcurrentSkipListSet weakly consistence
            if (i == 10) {
                copyOnWriteArraySet.add(15);
            }
        }
    }
}
