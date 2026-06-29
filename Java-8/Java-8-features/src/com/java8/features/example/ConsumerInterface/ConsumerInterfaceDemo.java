package com.java8.features.example.ConsumerInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerInterfaceDemo {

    public static void main(String[] args) {

        // Predicate --> Boolean valued function
        // Function --> Operation

        // Consumer
        // Supplier

        Consumer<String> consumer = x -> System.out.println(x);
        consumer.accept("Ram");

        Consumer<List<Integer>> consumer1 = x -> {
            for (int i : x) {
                System.out.println(i + 100);
            }
        };
        consumer1.accept(Arrays.asList(1, 2, 3, 4, 5));

        Consumer<List<Integer>> consumer2 = x -> {
            for (int i : x) {
                System.out.println(i);
            }
        };
        consumer2.andThen(consumer1).accept(Arrays.asList(1, 2, 3, 4, 5));
    }
}
