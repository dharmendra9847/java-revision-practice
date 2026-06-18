package com.multithreading.example.CompletableFuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureDemo {

    static void main(String[] args) throws ExecutionException, InterruptedException {

//        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(() -> {
//
//            try {
//                Thread.sleep(5000);
//                System.out.println("Worker");
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            return "Ok";
//        });

//        String result = completableFuture.get();
//        System.out.println(result);
//        System.out.println("Main");

        CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> {

            try {
                Thread.sleep(5000);
                System.out.println("Worker-1");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "Ok";
        });

        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> {

            try {
                Thread.sleep(5000);
                System.out.println("Worker-2");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "Ok";
        });

        CompletableFuture<Void> future = CompletableFuture.allOf(f1, f2);
//        future.get();
        future.join();
        System.out.println("Main");
    }
}
