package com.java8.features.example.StreamsAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOperationsDemo {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Terminal operation
        // 1. collect & toList()
//        list
//                .stream()
//                .map(x -> x * x)
//                .collect(Collectors.toList())
//                .forEach(System.out::println);

        list
                .stream()
                .map(x -> x * x)
                .toList()
                .forEach(System.out::println);

        // 2. forEach
        list.stream().forEach(System.out::println);

        // 3. reduce : Combines elements to produce a single result
        Optional<Integer> optionalInteger = list.stream()
//                .reduce((x, y) -> x + y);
                .reduce(Integer::sum);
        System.out.println(optionalInteger.get());

        // 4. count

        // 5. anyMatch(), allMatch(), nonMatch() --> (short-circuit method)
        boolean b = list.stream()
                .anyMatch(x -> x % 2 == 0);
        System.out.println("anyMatch : " + b);

        boolean b1 = list.stream()
                .allMatch(x -> x > 0);
        System.out.println("allMatch : " + b1);

        boolean b2 = list.stream()
                .noneMatch(x -> x < 0);
        System.out.println("noneMatch : " + b2);

        // 6. findFirst(), findAny() --> (short-circuit method)
        Integer integer = list.stream()
                .findFirst()
                .get();
        System.out.println("findFirst : " + integer);

        Integer integer1 = list.stream()
                .findAny()
                .get();
        System.out.println("findAny : " + integer1);

        // 7. toArray() : Stream into array
        Object[] array = Stream.of(15, 6, 14, 84, 90).toArray();
        for (Object arr : array) {
            System.out.println(arr.toString());
        }

        // 8. min / max
//        Optional<Integer> max = Stream.of(2, 44, 9, 4, 6, 59, 66, 33).max(Comparator.naturalOrder());
//        System.out.println("Max: " +  max.get());

//        Optional<Integer> max = Stream.of(2, 44, 9, 4, 6, 59, 66, 33).max((i, j) -> i - j);
//        System.out.println("Max: " +  max.get());

        Optional<Integer> max = Stream.of(2, 44, 9, 4, 6, 59, 66, 33).max((i, j) -> j - i);
        System.out.println("Max: " +  max.get());


        Optional<Integer> min = Stream.of(2, 44, 9, 4, 6, 59, 66, 33).min(Comparator.naturalOrder());
        System.out.println("Min: " +  min.get());

        // 9. forEachOrdered
        List<Integer> list4 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("Using forEach with parallel stream");
        list4.parallelStream().forEach(System.out::println);

        System.out.println("Using forEachOrdered with parallel stream");
        list4.parallelStream().forEachOrdered(System.out::println);



        // Examples : Filtering and Collecting Names
        List<String> list1 = Arrays.asList("Alice", "Charlie", "Morgon", "Bob", "Anna");
        System.out.println(list1.stream().filter(x -> x.length() > 3).collect(Collectors.toList()));

        // Example : Squaring and Sorting Numbers
        List<Integer> list2 = Arrays.asList(1, 20, 11, 12, 6, 7, 8, 9, 2, 3, 4, 5, 10);
        list2.stream()
                .map(x -> x * x)
                .sorted()
                .toList()
                .forEach(System.out::println);

        // Example : Summing Values
        list2.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x + x)
                .sorted()
                .forEach(System.out::println);

        Optional<Integer> optionalInteger1 = list2.stream()
                .filter(x -> x % 2 != 0)
                .reduce(Integer::sum);
        System.out.println(optionalInteger1.get());

        // Example : Counting Occurrences of a Character
        String sentence = "Hello World!";
        long count = sentence.chars().filter(x -> x == 'l').count();
        System.out.println(count);
        sentence.chars().filter(x -> x == 'l').forEach(x -> System.out.print(x + " "));

        //Example
        Stream<String> streamed = list1.stream();
        streamed.forEach(System.out::println); // terminal operation

        //List<String> list3 = streamed.map(String::toUpperCase).toList(); // exception : after terminal not use

        // stateful & stateless operation


    }
}
