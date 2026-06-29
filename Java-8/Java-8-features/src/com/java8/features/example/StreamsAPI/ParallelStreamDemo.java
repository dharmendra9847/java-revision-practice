package com.java8.features.example.StreamsAPI;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class ParallelStreamDemo {

    public static void main(String[] args) {

        // A type of stream that enables parallel processing of elements
        // Allowing multiple threads to process parts of the stream simultaneously
        // This can significantly improve performance for large data sets
        // Workload is distributed across multiple threads

        long startTime = System.currentTimeMillis();

        List<Integer> list = Stream.iterate(1, x -> x + 1).limit(20000).toList();
        List<Long> factorialList = list.stream()
                .map(ParallelStreamDemo::factorial)
                .toList();

        long endTime = System.currentTimeMillis();
        System.out.println("Time taken with sequential stream: " + (endTime - startTime));


        startTime = System.currentTimeMillis();
       factorialList = list.parallelStream()
                .map(ParallelStreamDemo::factorial)
                .toList();

        endTime = System.currentTimeMillis();
        System.out.println("Time taken with parallel stream: " + (endTime - startTime));

        // Parallel streams are most effective for CPU-Intensive or large datasets where tasks are independent
        // They may add overhead for simple tasks or small datasets
        // Parallel streams doesn't guarantee order of execution

        // Cumulative Sum (Relies on sequential order)
        // [1, 2, 3, 4, 5] --> [1, 3, 6, 10, 15]
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
//        int sum = 0;
//        List<Integer> cumulativeSum = numbers.parallelStream()
//                .map(x -> {
//                    int i = x + sum;
//                    sum = i;
//                    return i;
//                })
//                .toList();

//        AtomicInteger sum = new AtomicInteger();
//        List<Integer> cumulativeSum = numbers.parallelStream()
//                .map(x -> {
//                    int i = x + sum.get();
//                    sum.set(i);
//                    return i;
//                })
//                .toList();

        // parallel stream
//        AtomicInteger sum = new AtomicInteger();
//        List<Integer> cumulativeSum = numbers.parallelStream()
//                .map(x -> sum.addAndGet(x))
//                .toList();
//        System.out.println("Expected Cumulative Sum: [1, 3, 6, 10, 15]");
//        System.out.println("Actual result with parallel stream: " + cumulativeSum); // [8, 7, 11, 15, 5] because they don't independent

//        AtomicInteger sum = new AtomicInteger();
//        List<Integer> cumulativeSum = numbers.parallelStream()
//                .map(sum::addAndGet)
//                .toList();
//        System.out.println("Expected Cumulative Sum: [1, 3, 6, 10, 15]");
//        System.out.println("Actual result with parallel stream: " + cumulativeSum); // [8, 7, 11, 15, 5] because they don't independent


        // stream
//        AtomicInteger sum = new AtomicInteger();
//        List<Integer> cumulativeSum = numbers.stream()
//                .map(sum::addAndGet)
//                .toList();
//        System.out.println("Expected Cumulative Sum: [1, 3, 6, 10, 15]");
//        System.out.println("Actual result with stream: " + cumulativeSum); // [1, 3, 6, 10, 15]

        // sequential
//        AtomicInteger sum = new AtomicInteger();
//        List<Integer> cumulativeSum = numbers.stream()
//                .sequential()
//                .map(sum::addAndGet)
//                .toList();
//        System.out.println("Expected Cumulative Sum: [1, 3, 6, 10, 15]");
//        System.out.println("Actual result with stream: " + cumulativeSum); // [1, 3, 6, 10, 15]

        startTime = System.currentTimeMillis();
        factorialList = list.parallelStream()
                .map(ParallelStreamDemo::factorial)
                .sequential()
                .toList();

        endTime = System.currentTimeMillis();
        System.out.println("Time taken with parallel stream: " + (endTime - startTime));

    }

    private static long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
