package com.map.implementation.example.concurrentmashmap;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {

    static void main(String[] args) {

        ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();

        // Java 7: --> segment based locking --> (by default divided into 16 segments) --> smaller (independent) hashmaps
        // Only the segment being written to or read from is locked
        // read: do not required locking unless there is a write operation happening on the same segment
        // write: lock (put or update)

        // Java 8: --> No Segmentation
        //         --> Compare-And-Swap approach --> no locking except resizing (Value Greater Than Threshold) or collision (bucket)

        // Example of Compare-And-Swap approach
        // Thread A last saw --> x = 42
        // Thread A work --> x to 50
        // if x is still 42, then change it to 50 else don't change and retry
        // According to HashMap
        // put --> index

        // MAP --> SORTED --> THREAD SAFE --> ConcurrentSkipListMap
    }
}
