package com.map.implementation.example.sortedmap;

import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {

    public static void main(String[] args) {

        // Sorting Based on key
        SortedMap<String, Integer> mapString = new TreeMap<>();
        mapString.put("Alice", 71);
        mapString.put("Bob", 92);
        mapString.put("Carl", 103);
        mapString.put("David", 84);
        mapString.put("Emma", 95);

        System.out.println(mapString.size());
        System.out.println(mapString);

        // Sorting Based on key                               --------- comparator ---------
        SortedMap<Integer, String> mapInteger = new TreeMap<>((a,b)->   b-a);
        mapInteger.put(27, "Ram");
        mapInteger.put(22, "Shyam");
        mapInteger.put(103, "Kiran");
        mapInteger.put(48, "Sita");
        mapInteger.put(45, "Neha");
        mapInteger.put(10, "Navin");

        System.out.println(mapInteger.size());
        System.out.println(mapInteger);

        System.out.println("firstKey: " + mapInteger.firstKey());
        System.out.println("lastKey: " + mapInteger.lastKey());

        System.out.println("firstValue: " + mapInteger.get(27));
        System.out.println("lastValue: " + mapInteger.get(10));

        System.out.println("headMap: " + mapInteger.headMap(103)); // exclude
        System.out.println("tailMap: " + mapInteger.tailMap(103)); // include

        System.out.println("firstEntry: " + mapInteger.firstEntry());
        System.out.println("lastEntry: " + mapInteger.lastEntry());

        System.out.println("containsKey: " + mapInteger.containsKey(10));
        System.out.println("containsValue: " + mapInteger.containsValue("Ram"));

//        System.out.println("subMap: " + mapInteger.subMap(22, 45));

        // Sorting Based on key                               --------- comparator ---------
        NavigableMap<Integer, String> mapTreeInteger = new TreeMap<>((a, b)->   b-a);
        mapTreeInteger.put(127, "Ram");
        mapTreeInteger.put(122, "Shyam");
        mapTreeInteger.put(103, "Kiran");
        mapTreeInteger.put(148, "Sita");
        mapTreeInteger.put(145, "Neha");
        mapTreeInteger.put(110, "Navin");

        System.out.println("subMap: " + mapTreeInteger.subMap(145, 103));

    }

}
