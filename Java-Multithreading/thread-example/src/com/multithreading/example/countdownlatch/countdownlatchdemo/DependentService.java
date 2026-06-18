package com.multithreading.example.countdownlatch.countdownlatchdemo;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

//public class DependentService implements Callable<String> {
//
//    private final CountDownLatch countDownLatch;
//
//    public DependentService(CountDownLatch countDownLatch) {
//        this.countDownLatch = countDownLatch;
//    }
//
//    @Override
//    public String call() throws Exception {
//        try {
//            System.out.println(Thread.currentThread().getName() + " service started.");
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//        finally {
//            countDownLatch.countDown();
//        }
//
//        return "ok";
//    }
//}

//public class DependentService implements Runnable {
//
//    private final CountDownLatch countDownLatch;
//
//    public DependentService(CountDownLatch countDownLatch) {
//        this.countDownLatch = countDownLatch;
//    }
//
//    @Override
//    public void run() {
//        try {
//            System.out.println(Thread.currentThread().getName() + " service started.");
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//        finally {
//            countDownLatch.countDown();
//        }
//    }
//}

public class DependentService implements Runnable {

    private final CountDownLatch countDownLatch;

    public DependentService(CountDownLatch countDownLatch) {
        this.countDownLatch = countDownLatch;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(6000);
            System.out.println(Thread.currentThread().getName() + " service started.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        finally {
            countDownLatch.countDown();
        }
    }
}
