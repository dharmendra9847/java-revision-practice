package com.java8.features.example.BinaryOperator;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

public class BinaryOperatorDemo {

    public static void main(String[] args) {

        // BiFunction<T, U, R>
        BiFunction<String, String, String > biFunction = (str1, str2) -> str1 + str2;
        System.out.println(biFunction.apply("Hello", " World!"));

        // BinaryOperator<T> → Takes two arguments of type T and returns T.
        BinaryOperator<String> binaryOperator = (str1, str2) -> str1 + str2;
        System.out.println(binaryOperator.apply("Hello", " Java World!"));
    }
}
