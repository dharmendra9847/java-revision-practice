package com.multithreading.example.cyclicbarrier.cyclicbarrierexample;

import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierMainExample {

    static void main(String[] args) {

        int numOfThreads = 4;
        CyclicBarrier barrier = new CyclicBarrier(numOfThreads, () -> System.out.println("All subsystems are up and running. System startup complete."));

        Thread webServiceThread = new Thread(new SubSystem("Web Server", 2000, barrier));
        Thread databaseThread = new Thread(new SubSystem("Database", 4000, barrier));
        Thread cacheThread = new Thread(new SubSystem("Cache", 3000, barrier));
        Thread messagingServiceThread = new Thread(new SubSystem("Messaging Service", 3500, barrier));

        webServiceThread.start();
        databaseThread.start();
        cacheThread.start();
        messagingServiceThread.start();
    }
}
