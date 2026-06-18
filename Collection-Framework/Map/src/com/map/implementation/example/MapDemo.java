package com.map.implementation.example;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {

    static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Alice");
        map.put(2, "Bob");
        map.put(3, "Charlie");
        map.put(4, "Dave");
        map.put(5, "Emily");
        map.put(6, "Fred");
        map.put(7, "George");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}
