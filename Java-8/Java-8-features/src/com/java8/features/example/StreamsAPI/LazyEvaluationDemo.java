package com.java8.features.example.StreamsAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LazyEvaluationDemo {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("Alice", "Bob", "Carol", "David", "Eve");

        Stream<String> stream = list.stream()
                .filter(name -> {
                    System.out.println("Filtering: " + name);
                    return name.length() > 3;
                });

        System.out.println("Before terminal operation");

        List<String> collect = stream.collect(Collectors.toList());

        System.out.println("\nAfter terminal operation");
        System.out.println(collect);

    }
}
