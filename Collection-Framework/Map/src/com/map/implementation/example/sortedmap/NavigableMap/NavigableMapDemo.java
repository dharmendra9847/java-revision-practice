package com.map.implementation.example.sortedmap.NavigableMap;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapDemo {

    static void main(String[] args) {

        NavigableMap<Integer, String> navigableMap = new TreeMap<>();
        navigableMap.put(103,"Amit");
        navigableMap.put(101,"Rahul");
        navigableMap.put(105,"Neha");
        navigableMap.put(102,"Dharmendra");
        navigableMap.put(104,"Vikas");

        System.out.println("navigableMap: " + navigableMap);
        System.out.println("\nlowerKey: " + navigableMap.lowerKey(104));
        System.out.println("higherKey: " + navigableMap.higherKey(104));
        System.out.println("ceilingKey: " + navigableMap.ceilingKey(101));
        System.out.println("floorKey: " + navigableMap.floorKey(101));
        System.out.println("higherEntry: " + navigableMap.higherEntry(104));
        System.out.println("\ndescendingMap: " + navigableMap.descendingMap());
    }

}
