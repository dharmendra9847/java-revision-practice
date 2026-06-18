package com.map.implementation.example.ConcurrentSkipListMap;

import java.util.concurrent.ConcurrentSkipListMap;

public class ConcurrentSkipListMapDemo {

    static void main(String[] args) {

        // MAP --> SORTED --> THREAD SAFE --> ConcurrentSkipListMap
        // What is SkipList?
        //         --> A Skip List is a probabilistic data structure that allows for efficient search, insertion, and deletion operations.
        //         --> It is similar to a sorted linked list but with multiple layers that "skip" over portions of the list to provide faster access to elements.
        //         --> 1,2,3,4,5,6,7,8,9 (sorted, multiple layers, and fast access)
        //  Internal working of SkipList?
                // Layer 3: 1,5,9
                // Layer 2: 1,3,5,7,9
                // Layer 1: 1,2,3,4,5,6,7,8,9

        ConcurrentSkipListMap<String, Integer> map = new ConcurrentSkipListMap<>();
        map.put("Apple", 2);
    }
}
