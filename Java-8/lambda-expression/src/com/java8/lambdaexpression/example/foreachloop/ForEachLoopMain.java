package com.java8.lambdaexpression.example.foreachloop;

import java.util.Arrays;
import java.util.List;

public class ForEachLoopMain {
    static void main(String[] args) {

//        List<Integer> list = Arrays.asList(6, 4, 7, 23, 9, 0);

        // Using forEach loop
//        list.forEach((i) -> System.out.println(i));

        // Lambda can be replaced with method reference
//        list.forEach(System.out::println);

        // Using Enhance for loop
//        for (int i : list) {
//            System.out.println(i);
//        }

        // Stream Example: uses Stream API to calculate sum
//        System.out.println(list.stream().reduce(0, (a, b) -> a + b));

        List<Data> list = Arrays.asList(
                new Data("Charlie"),
                new Data("Bob"),
                new Data("Dave"),
                new Data("Alice")
        );
        
        list.forEach(data -> {
            if (data.getName().equals("Dave")) {
                System.out.print("Founder of dev: ");
            }
            System.out.println(data.getName());
        });
    }
}
