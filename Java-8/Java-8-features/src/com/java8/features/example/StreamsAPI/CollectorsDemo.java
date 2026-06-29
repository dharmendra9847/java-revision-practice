package com.java8.features.example.StreamsAPI;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

public class CollectorsDemo {

    public static void main(String[] args) {

        // Collectors is a utility class
        // provides a set of methods to create common collectors

        // 1. Collecting to a List
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Dave");
        List<String> collect = names.stream()
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println(collect);

        // 2. Collecting to a Set
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        Set<Integer> set = numbers.stream()
                .collect(Collectors.toSet());
        System.out.println(set);

        // 3. Collecting to a Specific Collection
        ArrayDeque<String> arrayDeque = names.stream()
                .collect(Collectors.toCollection(() ->
                        new ArrayDeque<>()));
        System.out.println(arrayDeque);

        // 4. Joining Strings
        // Concatenates stream elements inti a single string
        String join = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.joining(", "));
        System.out.println(join);

        // 5. Summarizing Data
        // Generates statistical summary (count, sum, min, average, max)
        List<Integer> list = Arrays.asList(2, 4, 8, 5, 8, 5, 9, 11);
        IntSummaryStatistics statistics = list.stream()
                .collect(Collectors.summarizingInt(x -> x));
        System.out.println(statistics);

        System.out.println("Count : " + statistics.getCount());
        System.out.println("Sum : " + statistics.getSum());
        System.out.println("Average : " + statistics.getAverage());
        System.out.println("Maximum : " + statistics.getMax());
        System.out.println("Minimum : " + statistics.getMin());


//        IntSummaryStatistics summaryStatistics = list.stream()
//                .collect(Collectors.summarizingInt(Integer::intValue));
//        System.out.println(summaryStatistics);
//
//        System.out.println("Count : " + summaryStatistics.getCount());
//        System.out.println("Sum : " + summaryStatistics.getSum());
//        System.out.println("Average : " + summaryStatistics.getAverage());
//        System.out.println("Min : " + summaryStatistics.getMin());
//        System.out.println("Max : " + summaryStatistics.getMax());


        // 6. Calculating Average
        Double averageInt = list.stream()
                .collect(Collectors.averagingInt(x -> x));
        System.out.println("AverageInt  : " + averageInt);

        // 7. Counting Element
        Long counted = list.stream()
                .collect(Collectors.counting());
        System.out.println("Counting: " + counted);

        // 8. Grouping Element
        List<String> words = Arrays.asList("Hello", "World", "Java8", "Streams", "Collectors", "Collecting");
//        Map<Integer, List<String>> listMap = words.stream()
//                .collect(Collectors.groupingBy(x -> x.length()));

        Map<Integer, List<String>> listMap = words.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("Map : " + listMap);


//        Map<Integer, String> joining = words.stream()
//                .collect(Collectors.groupingBy(String::length, Collectors.joining()));
//        System.out.println("Joining : " + joining);

        Map<Integer, String> joining = words.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.joining(", ")));
        System.out.println("Joining : " + joining);

        Map<Integer, Long> count = words.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println("Count  : " + count);

        TreeMap<Integer, Long> treeMap = words.stream()
                .collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.counting()));
        System.out.println("TreeMap  : " + treeMap);

        // 9. Partitioning Elements
        // Partitions elements into two groups (true and false) on a predicate
        Map<Boolean, List<String>> partitioningElements = words.stream()
                .collect(Collectors.partitioningBy(x -> x.length() > 5));
        System.out.println("Partitioning Elements : " + partitioningElements);

        // 10. Mapping and Collecting
        // Applies a mapping function before collecting
        List<String> strings = words.stream()
                .collect(Collectors.mapping(x -> x.toUpperCase(), Collectors.toList()));
        System.out.println("Mapping and Collecting : " + strings);

        // 11. toMap

        // Example 1: Collecting Names by Length
        List<String> example1 = Arrays.asList("Anna", "Bob", "Alexander", "Brain", "Alice");
        Map<Integer, List<String>> listMap1 = example1.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.toList()));
        System.out.println("Collecting Names by Length: " + listMap1);


        // Example 2: Counting Word Occurrences
        String sentence = "Hello world java Hello java8 world";
        Map<String, Long> collect1 = Arrays.stream(sentence.split(" "))
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println("Counting Word Occurrences: " + collect1);

        // Example 3: Partitioning Even and Odd Numbers
        List<Integer> integerList = Arrays.asList(5, 9, 9, 859, 26, 25, 95, 95, 56, 56);
        Map<Boolean, List<Integer>> partitionEvenOdd = integerList.stream()
                .distinct()
                .collect(Collectors.partitioningBy(x -> x % 2 == 0));
        System.out.println("Partitioning Even and Odd Numbers: " + partitionEvenOdd);

        // Example 4: Summing Values in a Map
        HashMap<String, Integer> items = new HashMap<>();
        items.put("Apple", 10);
        items.put("Banana", 20);
        items.put("Orange", 30);
        items.put("Cheery", 15);
        Optional<Integer> item = items.values().stream().reduce(Integer::sum);
        System.out.println("Total Items : " + item.get());

        Integer integer = items.values().stream().collect(Collectors.summingInt(x -> x));
        System.out.println("Sum of Items : " + integer);

        // Example 5: Creating a Map from Stream Elements
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cheery");
        Map<String, Integer> stringIntegerMap = fruits.stream().collect(Collectors.toMap(x -> x.toUpperCase(), x -> x.length()));
        System.out.println("Creating a Map from Stream Elements : "+ stringIntegerMap);

        // Example 6:
        List<String> word = Arrays.asList("Apple", "Banana", "Apple", "Orange", "Banana", "Apple");
        // Map<String, String> collect2 = word.stream().collect(Collectors.toMap(k -> k, v -> v)); // Duplicate key Apple
        //System.out.println(collect2);

        Map<String, Integer> stringIntegerMap1 = word.stream().collect(Collectors.toMap(k -> k, v -> 1, (x, y) -> (x + y)));
        System.out.println(stringIntegerMap1);


    }
}
