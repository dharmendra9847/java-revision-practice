package com.java8.features.example.BiConsumer;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class BiConsumerDemo {

    public static void main(String[] args) {

        // Consumer<T> → One Inputs → Action (No Result) --> void
        Consumer<Integer> consumer = x -> System.out.println(x);
        consumer.accept(100); // 100

        // BiConsumer → Two Inputs → Action (No Result)
        BiConsumer<String, Integer> biConsumer = (str, x) -> System.out.println(str.length() + x);
        biConsumer.accept("hello", 10); // 15

        // Supplier<T>
        Supplier<Integer> supplier = () -> 100;
        System.out.println(supplier.get()); // 100
    }
}
