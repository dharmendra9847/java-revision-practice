package com.multithreading.locks.example.unfairnessslock;

public class UnfairnessLockMain {

    static void main(String[] args) {

        UnfairnessLockExample example = new UnfairnessLockExample();

        // Anonymous new Runnable() can be replaced with lambda
//        Runnable task = new Runnable() {
//            @Override
//            public void run() {
//                example.accessResource();
//            }
//        };

        // Anonymous new Runnable() can be replaced with lambda
//        Runnable task = () -> example.accessResource();

        // Lambda can be replaced with method reference
        Runnable task = example::accessResource;

        Thread raju = new Thread(task, "Raju");
        Thread karan = new Thread(task, "Karan");
        Thread neha = new Thread(task, "Neha");

        raju.start();
        karan.start();
        neha.start();
    }
}
