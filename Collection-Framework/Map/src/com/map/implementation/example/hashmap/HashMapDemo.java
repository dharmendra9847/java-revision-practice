package com.map.implementation.example.hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();
        map.put(4, "Dave");
        map.put(5, "Emily");
        map.put(1, "Alice");
        map.put(3, "Charlie");
        map.put(6, "Fred");
        map.put(2, "Bob");

        System.out.println(map);
        System.out.println(map.get(3));

        String student = map.get(6);
        System.out.println(student);

        String s = map.get(67);
        System.out.println(s);

        System.out.println(map.containsKey(1));
        System.out.println(map.containsValue(student));
        System.out.println(map.containsValue("Charlie"));

//        Set<Integer> keys = map.keySet();
//        for (Integer key : keys) System.out.println(map.get(key));

//        for (Integer key : map.keySet()) System.out.println(map.get(key));

//        Set<Map.Entry<Integer, String>> entries = map.entrySet();
//
//        for (Map.Entry<Integer, String> entry : entries) {
//            entry.setValue(entry.getValue().toUpperCase());
//            System.out.println(entry.getKey() + " : " + entry.getValue());
//        }


        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            entry.setValue(entry.getValue().toUpperCase());
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

//        for (Map.Entry<Integer, String> entry : map.entrySet()) {
//            System.out.println(entry.getValue());
//        }

        String remove = map.remove(6);
        System.out.println(remove + ", Element Removed successfully!");

        boolean removed = map.remove(5, "Alice");
        System.out.println("Element Removed ? " + removed);

        System.out.println(map);
    }
}
