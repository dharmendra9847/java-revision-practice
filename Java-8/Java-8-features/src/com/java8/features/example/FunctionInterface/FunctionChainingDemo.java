package com.java8.features.example.FunctionInterface;

import java.util.function.Function;

public class FunctionChainingDemo {

    public static void main(String[] args) {

//        Function<String, String> function1 = x -> x.toUpperCase();
//        Function<String, String> function2 = x -> x.substring(0,3);

//        Function<String, String> stringStringFunction = function1.andThen(function2);
//        System.out.println(stringStringFunction.apply("Vipul"));

//        System.out.println(function1.andThen(function2).apply("Vinod"));


//        Function<Integer, Integer> function1 = x -> 2 * x;
//        Function<Integer, Integer> function2 = x -> x * x * x;
//
//        System.out.println(function1.andThen(function2).apply(5)); // 1000
//        System.out.println(function2.andThen(function1).apply(5)); // 250
//
//        System.out.println(function1.compose(function2).apply(5)); // 250
//        System.out.println(function2.compose(function1).apply(5)); // 1000

        Function<String, String> identity = Function.identity();
        System.out.println(identity.apply("Ram")); // Ram
    }
}
