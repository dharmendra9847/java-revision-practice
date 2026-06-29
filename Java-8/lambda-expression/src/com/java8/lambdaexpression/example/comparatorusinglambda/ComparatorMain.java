package com.java8.lambdaexpression.example.comparatorusinglambda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorMain {
    static void main(String[] args) {

        List<Data> list = new ArrayList<>();
        list.add(new Data("Bob"));
        list.add(new Data("Alice"));
        list.add(new Data("David"));
        list.add(new Data("Charlie"));
        list.add(new Data("Emily"));

        // STEP-1 Traditional Comparator
//        Collections.sort(list, new Comparator<Data>() {
//            @Override
//            public int compare(Data o1, Data o2) {
//                return o1.getName().compareTo(o2.getName());
//            }
//        });

        // STEP-2 List.sort()
//        list.sort(new Comparator<Data>() {
//            @Override
//            public int compare(Data o1, Data o2) {
//                return o1.getName().compareTo(o2.getName());
//            }
//        });

        // STEP-3 Lambda Expression
//        list.sort((o1, o2) -> o1.getName().compareTo(o2.getName()));
//        list.sort((o1, o2) -> {
//            return o1.getName().compareTo(o2.getName());
//        });

        // Sort by Name Length
        list.sort((o1, o2) -> {
            if (o1.getName().length() < o2.getName().length()) {
                return -1;
            } else if (o1.getName().length() > o2.getName().length()) {
                return 1;
            } else {
                return 0;
            }
        });

        // STEP-4 Method Reference
        //list.sort(Comparator.comparing(Data::getName));

//        for (Data d : list) {
//            System.out.println(d);
//        }

        System.out.println("===============================");
        System.out.printf("%-5s | %-20s%n", "ID", "NAME");
        System.out.println("-------------------------------");

        int id = 1;
        for (Data d : list) {
            // %-5s means string left-aligned with 5 spaces of padding
            // %-20s means string left-aligned with 20 spaces of padding
            System.out.printf("%-5d | %-20s%n", id++, d.getName());
        }

        System.out.println("===============================");


//        LambdaDemo lambdaDemo = (int x, float y) -> {
//            System.out.println("\nValue of y is: " + y);
//            System.out.println("The value of x will be returned by the method : ");
//            return x;
//        };
//        System.out.println(lambdaDemo.demo(1, 2));

        LambdaDemo lambdaDemo = (x, y) -> {
            System.out.println("\nValue of y is: " + y);
            System.out.println("The value of x will be returned by the method : ");
            return x;
        };
        System.out.println(lambdaDemo.demo(10, 20));
    }
}
