package com.multithreading.example.countdownlatch.countdownlatchdemo;

import java.util.concurrent.*;

public class CountDownLatchDemo {

    static void main(String[] args) throws ExecutionException, InterruptedException {

        // WITHOUT COUNTDOWNLATCH
//        ExecutorService executorService = Executors.newFixedThreadPool(3);
//        Future<String> future1 = executorService.submit(new DependentService());
//        Future<String> future2 = executorService.submit(new DependentService());
//        Future<String> future3 = executorService.submit(new DependentService());
//
//        future1.get();
//        future2.get();
//        future3.get();
//
//        System.out.println("All dependent services are done. Starting main service...");
//        executorService.shutdown();

//        int numberOfServices = 3;
//        ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);
//
//        CountDownLatch latch = new CountDownLatch(numberOfServices);
//        executorService.submit(new DependentService(latch));
//        executorService.submit(new DependentService(latch));
//        executorService.submit(new DependentService(latch));
//
//        latch.await();

        // for that example use Runnable
//        int numberOfServices = 3;
//        CountDownLatch latch = new CountDownLatch(numberOfServices);
//        for (int i = 0; i < numberOfServices; i++) {
//            new Thread(new DependentService(latch)).start();
//        }
//        latch.await();
//        System.out.println("Main service started.");

        // for that example use Runnable
        int numberOfServices = 3;
        CountDownLatch latch = new CountDownLatch(numberOfServices);
        for (int i = 0; i < numberOfServices; i++) {
            new Thread(new DependentService(latch)).start();
        }
        latch.await(5, TimeUnit.SECONDS);
        System.out.println("Main service started.");
    }
}
