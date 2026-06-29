package com.java8.features.example.BiFunction;

import java.util.function.BiFunction;
import java.util.function.Function;

public class BiFunctionDemo {

    public static void main(String[] args) {

        // Function<T,R> → One Input → Result
//        Function<String, Integer> function = (str) -> str.length();
//        System.out.println(function.apply("hello"));

        // BiFunction<T, U, R> → Two Inputs → Result
        BiFunction<String, String, Integer> biFunction = (x, y) -> x.length() + y.length();
        System.out.println(biFunction.apply("hello", "world"));
    }
}
