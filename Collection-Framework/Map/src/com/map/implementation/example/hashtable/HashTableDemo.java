package com.map.implementation.example.hashtable;

import java.util.HashMap;
import java.util.Hashtable;

public class HashTableDemo {

    static void main(String[] args) {

//        Hashtable<Integer, String> hashtable = new Hashtable<>();

        // Hashtable is synchronized
        // No null key or value
        // Legacy Class, replace with ConcurrentHashMap
        // Slower than HashMap because of synchronized (Overhead)
        // Only LinkedList in case of collision
        // All methods are synchronized

//        hashtable.put(25, "Alice");
//        hashtable.put(91, "Emma");
//        hashtable.put(33, "Frank");
//        hashtable.put(67, "Grace");
//        hashtable.put(10, "Henry");
//        hashtable.put(56, "Isabella");
//        hashtable.put(89, "Jack");
//        hashtable.put(14, "Kevin");
//        hashtable.put(72, "Liam");
//        hashtable.put(38, "Mia");

//        System.out.println(hashtable);
//        System.out.println("\nValue for key 56: " + hashtable.get(56));

//        hashtable.remove(91);
//        System.out.println("\nAfter removing key 91: " + hashtable);

//        hashtable.put(4, null); // Throws Exception
//        hashtable.put(null, "Value"); // Throws Exception

//        // Example of Concurrency using HashMap
//        HashMap<Integer, String> map = new HashMap<>();
//        Thread thread1 = new Thread(() -> {
//            for (int i = 0; i < 1000; i++) {
//                map.put(i, "value" + i);
//            }
//        });
//
//        Thread thread2 = new Thread(() -> {
//            for (int i = 0; i < 2000; i++) {
//                map.put(i, "value" + i);
//            }
//        });
//        thread1.start();
//        thread2.start();
//
//        try {
//            thread1.join();
//            thread2.join();
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//
//        System.out.println("\nFinal size of HashMap: " + map.size());

        // Example of Concurrency using Hashtable (Thread Safe)
        Hashtable<Integer, String> map = new Hashtable<>();
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                map.put(i, "value" + i);
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 2000; i++) {
                map.put(i, "value" + i);
            }
        });
        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\nFinal size of HashMap: " + map.size());
    }
}
