package com.executorframework.example.scheduledexecutorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceDemo {

    public static void main(String[] args) {

        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);

        // 1. schedule
//        scheduledExecutorService.schedule(
//                ()-> System.out.println("Task executed after 5 second delay!"),
//                5,
//                TimeUnit.SECONDS);

        // 2. scheduleAtFixedRate
//        scheduledExecutorService.scheduleAtFixedRate(
//                ()-> System.out.println("Task executed after every 5 second!"),
//                5,
//                5,
//                TimeUnit.SECONDS);
//
//        scheduledExecutorService.schedule(() -> {
//            System.out.println("Initiating shutdown...");
//            scheduledExecutorService.shutdown();
//        }, 20, TimeUnit.SECONDS);

        // 3. scheduleWithFixedDelay
//        scheduledExecutorService.scheduleWithFixedDelay(
//                () -> System.out.println("Task executed after every 5 second!"),
//                5,
//                5,
//                TimeUnit.SECONDS);
//        scheduledExecutorService.shutdown();

//        Executors.newScheduledThreadPool(1);
//        Executors.newFixedThreadPool(2);
//        Executors.newSingleThreadExecutor();

        // 4. newCachedThreadPool
        ExecutorService cachedThreadPool = Executors.newCachedThreadPool();
    }
}
