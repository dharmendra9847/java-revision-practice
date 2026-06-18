package com.executorframework.example;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class InvokeAllDemo {

    static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        Callable<Integer> callable1 = () -> {
            Thread.sleep(1000);
            System.out.println("Task-1");
            return 1;
        };

        Callable<Integer> callable2 = () -> {
            Thread.sleep(1000);
            System.out.println("Task-2");
            return 2;
        };

        Callable<Integer> callable3 = () -> {
            Thread.sleep(1000);
            System.out.println("Task-3");
            return 3;
        };

        List<Callable<Integer>> list = Arrays.asList(callable1, callable2, callable3);

//        List<Future<Integer>> futures = null;
//        try {
//            futures = executor.invokeAll(list, 10, TimeUnit.SECONDS);
//            //System.out.println("Size : " + futures.size());
//        }  catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//
//        for (Future<Integer> future : futures) {
//            try {
//                System.out.print(future.get() + " ");
//            } catch (CancellationException e) {
//                System.out.println("Task Cancelled");
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            } catch (ExecutionException e) {
//                e.printStackTrace();
//            }
//        }

        try {
            Integer integer = executor.invokeAny(list);
            System.out.println(integer);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        executor.shutdown();
        System.out.println("\nHello World!");
    }
}
