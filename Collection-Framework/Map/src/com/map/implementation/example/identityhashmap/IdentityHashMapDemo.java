package com.map.implementation.example.identityhashmap;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashMapDemo {

    static void main(String[] args) {

        String key1 = new String("key");
        String key2 = new String("key");

        // IdentityHashMap
        System.out.println(System.identityHashCode(key1));
        System.out.println(System.identityHashCode(key2));

        // String
        System.out.println(key1.hashCode());
        System.out.println(key2.hashCode());

//        Map<String, Integer> map = new HashMap<>();
        // hashcode and not run equals method here

        Map<String, Integer> map = new IdentityHashMap<>();
        // IdentityHashMap and Check equality (==) reference memory address check

        map.put(key1, 1); // key, 1
        map.put(key2, 2); // key, 2

        // Internal
//        if (key1.equals(key2)) {
//            // Key matches, return the value
//            System.out.println(map.get(key1));
//        }

        System.out.println(key1.equals(key2));
//        System.out.println(map.get(key1));

        // equals method
        System.out.println(map);
    }
}
