package com.java8.features.example.UnaryOperator;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class UnaryOperatorDemo {

    public static void main(String[] args) {

        // Function<T, R>
        Function<Integer, Integer> integerFunction = i -> i * i;
        Function<String, String> stringFunction = str -> str.toLowerCase();

        // UnaryOperator<T> → Takes one argument of type T and returns T.
        UnaryOperator<Integer> unaryOperator = i -> i * i * i;
        System.out.println(unaryOperator.apply(3)); // 27

        UnaryOperator<String> stringUnaryOperator = str -> str.toUpperCase();
        System.out.println(stringUnaryOperator.apply("hello")); // HELLO

    }
}
