package com.executorframework.example;

import java.util.concurrent.*;

public class UsingExecutorFramework {
    static void main(String[] args) {

        long startTime = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(9);
        for (int i = 1; i < 10; i++) {
            int finalI = i;
            executor.submit(()-> {
                long result = factorial(finalI);
                //System.out.println(result);
            });
        }
        executor.shutdown();
        try {
            executor.awaitTermination(100, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        //System.out.println("Total execution time: " + (System.currentTimeMillis() - startTime));


        ExecutorService executor2 = Executors.newSingleThreadExecutor();
//        Future<Integer> future = executor2.submit(() -> 45);
        Future<String> future = executor2.submit(() -> "Hello World");
//        try {
//           // System.out.println(future.get());
//        } catch (InterruptedException e) {
//           Thread.currentThread().interrupt();
//        }
        if (future.isDone()) {
            //System.out.println("Task will be done!");
        }
        executor2.shutdown();

//        try {
//            System.out.println("\nFuture: " + future.get());
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }


        ExecutorService executor3 = Executors.newFixedThreadPool(3);
        for (int i = 1; i < 10; i++) {
            int finalI = i;
            executor3.submit(()-> {
                long result = factorial(finalI);
                System.out.println(result);
            });
        }
        executor3.shutdown();
        try {
            while (!executor3.awaitTermination(10, TimeUnit.MILLISECONDS)) {
                System.out.println("Waiting for tasks to be done!");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Total execution time: " + (System.currentTimeMillis() - startTime));


    }

    private static long factorial(int n){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        long result = 1;
        for (int i = 1; i < n; i++) {
            result *= i;
        }
        return result;
    }

}
