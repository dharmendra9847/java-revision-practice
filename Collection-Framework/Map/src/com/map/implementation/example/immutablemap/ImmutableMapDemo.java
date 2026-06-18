package com.map.implementation.example.immutablemap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapDemo {

    static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);
        map.put("four", 4);
        map.put("five", 5);

        Map<String, Integer> map1 = Collections.unmodifiableMap(map);
        map1.put("one", 1);
        map1.put("two", 2);

        System.out.println(map1);

        // Since Java 9
        Map<String, Integer> map2 = Map.of("one", 1, "two", 2, "three", 3, "four", 4, "five", 5);
        map2.put("one", 1);
        map2.put("two", 2);

        System.out.println(map2);
        // Explain limitations of Map.of() --> put only 10 entries

        Map<String, Integer> map3 = Map.ofEntries(Map.entry("one", 1), Map.entry("two", 2));
        map3.put("one", 1);
        map3.put("two", 2);

        System.out.println(map3);
    }
}
