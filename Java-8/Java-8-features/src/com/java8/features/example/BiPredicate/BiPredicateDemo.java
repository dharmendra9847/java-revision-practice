package com.java8.features.example.BiPredicate;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class BiPredicateDemo {

    public static void main(String[] args) {

        // Predicate<T> → One Input → Decision (boolean --> true/false)
//        Predicate<Integer> predicate = x -> x % 2 == 0;
//        System.out.println(predicate.test(4)); // true

        // BiPredicate → Two Inputs → Decision (true/false)
//        BiPredicate<Integer, Integer> biPredicateAnd = (x, y) -> x % 2 == 0 && y % 2 == 0;
//        boolean result = biPredicateAnd.test(4, 5);
//        System.out.println(result); // false

//        BiPredicate<Integer, Integer> biPredicateOr = (x, y) -> x % 2 == 0 || y % 2 == 0;
//        boolean answer = biPredicateOr.test(4, 5);
//        System.out.println(answer); // true

        BiPredicate<String, Integer> biPredicate = (str, x) -> str.length() == x;
        System.out.println(biPredicate.test("hello", 10)); // false

    }
}
