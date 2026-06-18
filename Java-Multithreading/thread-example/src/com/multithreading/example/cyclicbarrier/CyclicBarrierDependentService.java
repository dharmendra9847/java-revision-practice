package com.multithreading.example.cyclicbarrier;

import java.util.concurrent.Callable;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierDependentService implements Callable<String> {

    private final CyclicBarrier cyclicBarrier;

    public CyclicBarrierDependentService(CyclicBarrier cyclicBarrier) {
        this.cyclicBarrier = cyclicBarrier;
    }

    @Override
    public String call() throws Exception {

        System.out.println(Thread.currentThread().getName() + " service started.");
        Thread.sleep(1000);
        System.out.println(Thread.currentThread().getName() + " is waiting at the barrier .");
        cyclicBarrier.await();

        return "ok";
    }
}
