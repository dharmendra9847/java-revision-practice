package com.java8.features.example.StreamsAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamsAPIDemo {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 5, 4, 6);
        numbers.stream()
                .filter(number -> number % 2 == 0)
                .forEach(System.out::println);

        // CREATING STREAMS
            // 1. From List
            List<Integer> numbers2 = Arrays.asList(1, 2, 3, 5, 4, 6);
            Stream<Integer> stream = numbers2.stream();
            stream.forEach(System.out::println);

            // 2. From Array
            String[] strings = {"a", "b", "c", "d", "e", "f", "g"};
            Arrays.stream(strings).forEach(System.out::println);

            // 3. Using Stream.of()
            Stream<String> names = Stream.of("Alice", "Bob", "Charlie");
            names.map(String::toUpperCase).forEach(System.out::println);

            // 4. Infinite Streams
            Stream<Integer> generate = Stream.generate(() -> 100);
//            generate.forEach(System.out::println);

            Stream.iterate(1, x -> x + 1).limit(20).forEach(System.out::println);


    }
}
