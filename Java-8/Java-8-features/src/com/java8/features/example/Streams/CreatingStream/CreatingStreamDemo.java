package com.java8.features.example.Streams.CreatingStream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreatingStreamDemo {

    public static void main(String[] args) {

        // Collection
        List<String> list = Arrays.asList("Watermelon", "Banana", "Grapes", "Cherry");
        Stream<String> stream = list.stream();

        // Array
        String[] array = {"Watermelon", "Banana", "Grapes", "Cherry"};
        Stream<String> stream1 = Arrays.stream(array);

        // Stream
        Stream<Integer> integerStream = Stream.of(10, 20, 40, 30, 25);

        // loop
        Stream<Integer> iterate = Stream.iterate(0, n -> n + 1).limit(100);
        iterate.forEach(System.out::println);

        // supplier
        Stream<String> limit = Stream.generate(() -> "Hello").limit(5);
        limit.forEach(System.out::println);

        Stream<Integer> stream2 = Stream.generate(() -> (int) (Math.random() * 100)).limit(5);
        stream2.forEach(System.out::println);

    }
}
