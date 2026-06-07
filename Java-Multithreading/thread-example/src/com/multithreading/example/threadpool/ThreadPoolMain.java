package com.multithreading.example.threadpool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolMain {

    static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(5);

        SomeThread t1  = new SomeThread("Ramu");
        SomeThread t2  = new SomeThread("Shyam");
        SomeThread t3  = new SomeThread("Mohan");
        SomeThread t4  = new SomeThread("Sohan");
        SomeThread t5  = new SomeThread("Aman");
        SomeThread t6  = new SomeThread("Rahul");
        SomeThread t7  = new SomeThread("Vikas");
        SomeThread t8  = new SomeThread("Karan");
        SomeThread t9  = new SomeThread("Arjun");
        SomeThread t10 = new SomeThread("Neha");
        SomeThread t11 = new SomeThread("Priya");
        SomeThread t12 = new SomeThread("Ankit");

        executor.execute(t1);
        executor.execute(t2);
        executor.execute(t3);
        executor.execute(t4);
        executor.execute(t5);
        executor.execute(t6);
        executor.execute(t7);
        executor.execute(t8);
        executor.execute(t9);
        executor.execute(t10);
        executor.execute(t11);
        executor.execute(t12);
        executor.shutdown();

//        t1.start();
//        t2.start();
//        t3.start();
//        t4.start();
//        t5.start();
//        t6.start();
//        t7.start();
//        t8.start();
//        t9.start();
//        t10.start();
//        t11.start();
//        t12.start();

    }
}
