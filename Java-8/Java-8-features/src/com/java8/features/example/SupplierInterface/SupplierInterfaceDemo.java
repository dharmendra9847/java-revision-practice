package com.java8.features.example.SupplierInterface;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class SupplierInterfaceDemo {

    public static void main(String[] args) {

        // Supplier
//        Supplier<Integer> supplier = () -> 1;
//        System.out.println(supplier.get());

        // Predicate
        Predicate<Integer> predicate = x -> x % 2 == 0;

        // Function
        Function<Integer, Integer> function = x -> x * x;

        // Consumer
        Consumer<Integer> consumer = x -> System.out.println(x);

        // Supplier
        Supplier<Integer> supplier = () -> 100;

        if (predicate.test(supplier.get())) {
            consumer.accept(function.apply(supplier.get()));
        }
    }
}
