package com.java8.features.example.Streams.StreamOperations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamOperationsDemo {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(58, 15, 52, 56, 54, 95, 65, 98, 90, 96, 6, 9, 25, 45,98, 90, 96, 6, 9, 25, 45);
        List<Integer> filterList = list.stream()
                .filter(x -> x % 2 == 0)
                .distinct()
                .sorted()
                .toList();
        System.out.println(filterList);

        List<Integer> mappedList = filterList.stream()
                .map(x -> x / 2)
                .sorted((a,b) -> b - a)
                .limit(3)
                .skip(1)
                .toList();
        System.out.println(mappedList);

        List<Integer> filterList1 = list.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x / 2)
                .filter(y -> y % 2 != 0)
                .distinct()
                .toList();
        System.out.println(filterList1);

        List<Integer> integerList = Stream.iterate(0, x -> x + 1)
                .limit(101)
                .skip(1)
                .filter(x -> x % 2 == 0)
                .distinct()
                .sorted()
                .peek(System.out::println)
                .toList();

        Integer integerStream = Stream.iterate(0, x -> x + 1)
                .limit(101)
                .map(x -> x / 20)
                .distinct()
                .peek(System.out::println)
                .max((a, b) -> a - b)
                .get();
        System.out.println("Max : " + integerStream);

        long count = Stream.iterate(0, x -> x + 1)
                .limit(101)
                .map(x -> x / 20)
                .distinct()
                .count();
        System.out.println("Count : " + count);

        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 0);
        integers.parallelStream();

    }
}
