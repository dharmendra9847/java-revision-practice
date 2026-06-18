package com.map.implementation.example.linkedhashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {

    public static void main(String[] args) {

        // ORDER MAINTAINED LinkedHashMap
        LinkedHashMap<String, Integer> linkedHashMap = getStringIntegerLinkedHashMap();

        for (Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        HashMap<String, Integer> map = new HashMap<>();
        LinkedHashMap<String, Integer> linkedHashMap1 = new LinkedHashMap<>(map);

        map.put("Alice", 91);
        map.put("Bob", 80);
        map.put("Carl", 58);

        Integer result = map.getOrDefault("Dharmendra", 91);
        Integer absent = map.putIfAbsent("Alice", 95);
        System.out.println(result);
        System.out.println(absent);


        // ORDER NOT MAINTAINED BY HASHMAP
//        HashMap<String, Integer> hashMap = new HashMap<>();
//        hashMap.put("Orange", 10);
//        hashMap.put("Apple", 20);
//        hashMap.put("Banana", 13);
//
//        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
//            System.out.println(entry.getKey() + " : " + entry.getValue());
//        }
    }

    private static LinkedHashMap<String, Integer> getStringIntegerLinkedHashMap() {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>(10, 0.3f, true); // double linked list
        linkedHashMap.put("Orange", 10);
        linkedHashMap.put("Apple", 20);
        linkedHashMap.put("Banana", 13);
        linkedHashMap.put("Grapes", 13);
        linkedHashMap.put("Watermelon", 13);
        linkedHashMap.put("Luchi", 13);
        linkedHashMap.put("Pineapple", 22);
        linkedHashMap.put("Guava", 23);

        linkedHashMap.get("Banana");
        linkedHashMap.get("Orange");
        linkedHashMap.get("Apple");
        linkedHashMap.get("Apple");
        linkedHashMap.get("Orange");
        linkedHashMap.get("Watermelon");
        return linkedHashMap;
    }
}
