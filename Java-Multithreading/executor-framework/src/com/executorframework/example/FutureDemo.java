package com.executorframework.example;

import java.util.concurrent.*;

public class FutureDemo {

    static void main(String[] args) {

        // 1st Example
//        ExecutorService executor = Executors.newFixedThreadPool(3);
//
//        for (int i = 0; i < 10; i++) {
//            int finalI = i;
//            Future<?> future = executor.submit(() -> {
//                long result = factorial(finalI);
//                System.out.println(result);
//            });
//        }
//        executor.shutdown();

        // 2nd Example
//        ExecutorService executor2 = Executors.newSingleThreadExecutor();
//        Future<Integer> future = executor2.submit(() -> 42);
//        try {
//            System.out.println(future.get());
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }
//        executor2.shutdown();

        // 3rd Example
//        ExecutorService executor3 = Executors.newSingleThreadExecutor();
//        Future<?> future = executor3.submit(() ->
//                System.out.println("Hello World!"));
//        if (future.isDone()) {
//            System.out.println("Task will done!");
//        }
//        try {
//            System.out.println(future.get());
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }
//        executor3.shutdown();

//        // 4th Example
//        ExecutorService executor4 = Executors.newSingleThreadExecutor();
//        Future<?> future = executor4.submit(() ->
//                System.out.println("Hello World!"));
//        try {
//            System.out.println(future.get());
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }
//        if (future.isDone()) {
//            System.out.println("Task will done!");
//        }
//        executor4.shutdown();

        // 5th Example
//        ExecutorService executor5 = Executors.newSingleThreadExecutor();
//        Future<String> future = executor5.submit(() ->"Hello World!");
//        try {
//            System.out.println(future.get());
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }
//        if (future.isDone()) {
//            System.out.println("Task will done!");
//        }
//        executor5.shutdown();

        // 6th Example
//        ExecutorService executor6 = Executors.newSingleThreadExecutor();

        //Runnable runnable = () -> System.out.println("Hello World"); // No Return
        //Runnable runnable = () -> "Hello World!"; // No Return

//        Callable<String> callable = () -> "Hello World!"; // Return SOMETHING
//        Future<String> future = executor6.submit(callable);
//        try {
//            System.out.println(future.get());
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }
//        if (future.isDone()) {
//            System.out.println("Task will done!");
//        }
//        executor6.shutdown();

        // 7th Example
//        ExecutorService executor7 = Executors.newSingleThreadExecutor();
//        Future<?> future = executor7.submit(() ->
//            System.out.println("Hello World!"), "success");
//        try {
//            System.out.println(future.get());
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }
//        executor7.shutdown();

        // 8th Example
        ExecutorService executor8 = Executors.newFixedThreadPool(2);
        Future<Integer> future = executor8.submit(() -> 1 + 2);
        try {
            Integer integer = future.get();
            System.out.println("Sum is : " + integer);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        executor8.shutdown();
        System.out.println(executor8.isShutdown());

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(executor8.isTerminated());
    }

    // Factorial
    private static long factorial(int n) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (n == 0) return 1;
        return n * factorial(n - 1);
    }
}
