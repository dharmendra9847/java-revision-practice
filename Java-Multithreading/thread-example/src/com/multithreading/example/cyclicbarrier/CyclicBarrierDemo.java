package com.multithreading.example.cyclicbarrier;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CyclicBarrierDemo {

    public static void main(String[] args) {

        int numberOfServices = 5;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);

        CyclicBarrier barrier = new CyclicBarrier(numberOfServices);

        executorService.submit(new CyclicBarrierDependentService(barrier));
        executorService.submit(new CyclicBarrierDependentService(barrier));
        executorService.submit(new CyclicBarrierDependentService(barrier));
        executorService.submit(new CyclicBarrierDependentService(barrier));
        executorService.submit(new CyclicBarrierDependentService(barrier));

        System.out.println("Main service started.");
        barrier.reset();
        executorService.shutdown();
    }
}
