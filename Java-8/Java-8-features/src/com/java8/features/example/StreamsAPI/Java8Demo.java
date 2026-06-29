package com.java8.features.example.StreamsAPI;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class Java8Demo {

    public static void main(String[] args) {

        // Java 8 :--> minimal code, Functional Programming
        // The Main Features Introduced in Java 8 :--> Lambda Expression, Streams, and Date & Time APIs etc...

        // LAMBDA EXPRESSION (is an anonymous function (no access modifier, no return type and no name)
        // WITHOUT LAMBDA EXPRESSION
        Thread thread1 = new Thread(new Task());
        thread1.start();

        // WITH LAMBDA EXPRESSION
        Thread thread2 = new Thread(()-> System.out.println("Thread2 : " + "Hello World!"));
        thread2.start();

        MathOperation sum = (a, b) -> a + b;
        System.out.println(sum.add(2,6)); // 8

        MathOperation sub = (a, b) -> a - b;
        System.out.println(sub.add(20,6)); // 14


        // Predicate<t> --> Functional interface (boolean valued function)
        Predicate<Integer> isEven = x -> x % 2 == 0;
        System.out.println(isEven.test(20)); // true

        Predicate<String> isWordStartingWithA =  x -> x.toLowerCase().startsWith("a");
        System.out.println(isWordStartingWithA.test("Ankit")); // true

        Predicate<String> isWordEndingWithT =  x -> x.toLowerCase().endsWith("t");
        System.out.println(isWordEndingWithT.test("Arun")); // false

        Predicate<String> and = isWordStartingWithA.and(isWordEndingWithT);
        System.out.println(and.test("Aniket")); // true


        // Function<T, R> --> Work for you
        Function<Integer, Integer> doubleIT = x -> 2 * x;
        System.out.println("doubleIT : " + doubleIT.apply(50));

        Function<Integer, Integer> tripleIT = x -> 3 * x;
        Integer andThen = doubleIT.andThen(tripleIT).apply(50);
        System.out.println("andThen : " + andThen);

        Integer composeIT = doubleIT.compose(tripleIT).apply(50);
        System.out.println("composeIT : " + composeIT);

        Function<Integer, Integer> identity = Function.identity();
        System.out.println("identity : " + identity.apply(500));

        // Consumer<T>
//        Consumer<Integer> consumer = x -> System.out.println(x); // Lambda Expression
        Consumer<Integer> consumer = System.out::println; // Method Reference
        consumer.accept(20);

        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);
        Consumer<List<Integer>> listConsumer = x -> {
            for(Integer i : x){
                System.out.println(i);
            }
        };
        listConsumer.accept(list);

        // Supplier<T>
        Supplier<Integer> supplier = () -> 20;
        System.out.println("supplier: " + supplier.get());

        Supplier<String> giveHelloWorld = () -> "Hello World!";
        System.out.println("giveHelloWorld: " + giveHelloWorld.get());

        // Combined all with example
        Predicate<Integer> even = x -> x % 2 == 0;
        Function<Integer, Integer> function = x -> x * x;
        Consumer<Integer> consumerAll = System.out::println; // Method Reference
        Supplier<Integer> supplierAll = () -> 200;

        if (even.test(supplierAll.get())) {
            consumerAll.accept(function.apply(supplierAll.get()));
        }

        // BiPredicate<T, U>, BiFunction<T, U, R>, BiConsumer<T, U>

        // BiPredicate<T, U>
        BiPredicate<Integer, Integer> biPredicate = (x, y) -> (x + y) % 2 == 0;
        System.out.println(biPredicate.test(20, 30)); // true

        // BiFunction<T, U, R>
        BiFunction<String, String, Integer> biFunction = (x, y) -> (x + y).length();
        System.out.println(biFunction.apply("Hello", "World"));

        // BiConsumer<T, U>
        BiConsumer<Integer, String> biConsumer =  (x, y) -> {
            System.out.println(x);
            System.out.println(y);
        };

        // UnaryOperator<T>, BinaryOperator
        UnaryOperator<Integer> unaryOperator = x -> x * x;
        System.out.println(unaryOperator.apply(5));

        BinaryOperator<Integer> binaryOperator = (x, y) -> x * y;
        System.out.println(binaryOperator.apply(5, 5));

        // Method Reference --> use method without invoking & in place of lambda expression
        List<String> students = Arrays.asList("Ram", "Shyam", "Ghanshyam");
        students.forEach(x -> System.out.print(x + " ")); // Lambda Expression
        System.out.println();
        students.forEach(System.out::println); // Method Reference


        // Constructor Reference
        List<String> fruitsName = Arrays.asList("Apple", "Cherry", "Banana", "Pineapple");
//        List<Fruits> fruitsList = fruitsName.stream().map(x -> new Fruits(x)).collect(Collectors.toList());
//        List<Fruits> fruitsList = fruitsName.stream().map(x -> new Fruits(x)).toList();
        List<Fruits> fruitsList = fruitsName.stream().map(Fruits::new).toList();
        fruitsList.forEach(System.out::println);
    }
}

class Task implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread1 : " + "Hello World");
    }
}

class Addition implements MathOperation {
    @Override
    public int add(int a, int b) {
        return a + b;
    }
}

interface MathOperation {
    int add(int a, int b);
}

class Fruits {
    String fruitsName;

    public Fruits(String fruitsName) {
        this.fruitsName = fruitsName;
    }

    @Override
    public String toString() {
        return "Fruits{" +
                "fruitsName='" + fruitsName + '\'' +
                '}';
    }
}
