package com.java8.features.example.StreamsAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateOperationsDemo {

    public static void main(String[] args) {

        // Intermediate operations transform a stream into another stream
        // They are lazy, meaning they don't execute util a terminal operation is invoked.

        // 1. filter()
        List<String> list = Arrays.asList("Charlie", "Alice", "Bob", "Charlie");
        list.stream()
//                .filter(x -> x.equals("Bob"))
                .filter(y -> y.toLowerCase().startsWith("c"))
                .forEach(System.out::println);

        // 2. map()
        Stream<String> stringStream = list
                .stream()
//                .map(x -> x.toLowerCase());
                .map(String::toLowerCase);

        // 3. sorted()
        Stream<String> sorted = list
                .stream()
                .sorted((a, b) -> b.length() - a.length());
        sorted.forEach(System.out::println);

        // 4. distinct()
        long count = list.stream()
                .filter(y -> y.toLowerCase().startsWith("c"))
                .distinct()
                .count();
        System.out.println(count);

        // 5. limit()
        long count1 = Stream
                .iterate(1, x -> x + 1)
                .limit(100)
                .count();
        System.out.println(count1);

        // 6. skip()
        Stream<Integer> limit = Stream
                .iterate(1, x -> x + 2)
                .skip(5)
                .limit(10);
        limit.forEach(System.out::println);

        // 7. peek()
        // Performs an action on each element as it is consumed.
        Stream.iterate(1, x -> x + 1)
                .skip(10)
                .limit(100)
                .peek(System.out::println)
                .count();

        // 8. flatMap
        // Handle streams of collections, lists, or arrays where each element is itself a collection
        // Flatten nested structures (e.g., lists within lists), so that they can be processed as a single sequence of elements
        // Transform and flatten elements at the same time.
        List<List<String>> listOfList = Arrays.asList(
                Arrays.asList("apple", "banana"),
                Arrays.asList("orange", "kiwi"),
                Arrays.asList("peer", "grapes")
        );
        System.out.println(listOfList.get(1).get(1));
        List<String> stringList = listOfList.stream()
                .flatMap(l -> l.stream())
                .map(String::toUpperCase)
                .toList();
        System.out.println(stringList);

       List<String> sentences = Arrays.asList(
                "Hello World",
                "Java streams are powerful",
                "flatMap is useful"
        );
        List<String> strings = sentences.stream()
                .flatMap(sentence ->
                        Arrays.stream(sentence.split(" ")))
                .map(String::toUpperCase)
                .toList();
        System.out.println(strings);



    }
}
