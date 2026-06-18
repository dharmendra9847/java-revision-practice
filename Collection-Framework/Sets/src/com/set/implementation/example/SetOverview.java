package com.set.implementation.example;

import java.util.*;
import java.util.concurrent.ConcurrentSkipListSet;

public class SetOverview {

    static void main(String[] args) {

        // Set is a collection that cannot contain duplicate elements
        // Faster operations
        // Map --> HashMap, LinkedHashMap, TreeMap, EnumMap
        // Set --> HashSet, LinkedHashSet, TreeSet, EnumSet

        // Unordered
        Set<Integer> set = new HashSet<>();
//        Map<Integer, String> map = new HashMap<>();
//        Set<Integer> integers = map.keySet();
        set.add(51);
        set.add(12);
        set.add(33);
        set.add(84);
        set.add(5);
        set.add(12);
        set.add(33);

//        System.out.println("HashSet Size: " + set.size());
//        System.out.println(set);
//        System.out.println(set.contains(12));
//        System.out.println(set.remove(84));
//        set.clear();
//        System.out.println(set.isEmpty()); // true
//
//        for (Integer i : set) {
//            System.out.println(i);
//        }

        // Ordered
        Set<Integer> integers = new LinkedHashSet<>();

        integers.add(51);
        integers.add(12);
        integers.add(33);
        integers.add(84);
        integers.add(5);
        integers.add(12);
        integers.add(33);

//        System.out.println("\nLinkedHashSet Size: " + integers.size());
//        System.out.println(integers);

        // For Thread safety
        Set<Integer> synchronizedSet = Collections.synchronizedSet(set); // Not Recommended use alternative ConcurentSkipListSet / ConcurentSkipListMap

        // Example
//        Set<Integer> synchronizedSet1 = Collections.synchronizedSet(new TreeSet<>());
//        synchronized (synchronizedSet1) {
//            for (Integer i : synchronizedSet1) {
//                // Safe iteration
//                System.out.println(i);
//            }
//        }

        // alternative For Thread safety --> built in thread safe
        //ConcurrentSkipListSet<Integer> concurrentSkipListSet = new ConcurrentSkipListSet<>();
        //NavigableSet<Integer> concurrentSkipListSet = new ConcurrentSkipListSet<>();
        //SortedSet<Integer> concurrentSkipListSet = new ConcurrentSkipListSet<>();
        Set<Integer> concurrentSkipListSet = new ConcurrentSkipListSet<>();

        // unmodifiable
        Set<Integer> integerSet = Set.of(14, 1, 44, 45, 85, 65, 574, 554, 656, 47, 564, 654, 454, 144, 154, 40, 10, 54, 6554, 6, 405);
        Collections.unmodifiableSet(integerSet);
    }
}
