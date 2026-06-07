package com.multithreading.example.deadlock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockMain {

    static Lock lock1 = new ReentrantLock();
    static Lock lock2 = new ReentrantLock();

    public static void main(String[] args) {

//        String lock1 = "lock1";
//        String lock2 = "lock2";

        Thread t1 = new Thread(() -> {

            // To prevention with trylock
            boolean flagLock1 = false;
            boolean flagLock2 = false;

            while (true) {
                try {
                    flagLock1 = lock1.tryLock(10, TimeUnit.MICROSECONDS);
                    flagLock2 = lock2.tryLock(10, TimeUnit.MICROSECONDS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    if (flagLock1) {
                        System.out.println(Thread.currentThread().getName() + " is locked.");
                        lock1.unlock();
                    } if (flagLock2) {
                        System.out.println(Thread.currentThread().getName() + " is locked.");
                        lock2.unlock();
                    }
                    if (flagLock1 && flagLock2) {
                        break;
                    }
                }
            }

//            lock1.lock();
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
//            System.out.println("Thread1, lock1");
//            lock2.lock();
//            System.out.println("Thread1, lock2");
//            lock2.unlock();
//            lock1.unlock();


//            synchronized (lock1) {
//                try {
//                    Thread.sleep(10);
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                }
//                System.out.println("Thread1, lock1");
//
//                synchronized (lock2) {
//                    System.out.println("Thread1, lock2");
//                }
//            }
//            System.out.println("t1 start");
        }, "Ram");

        Thread t2 = new Thread(() -> {

            // To prevention with trylock
            boolean flagLock1 = false;
            boolean flagLock2 = false;

            while (true) {
                try {
                    flagLock1 = lock1.tryLock(10, TimeUnit.MICROSECONDS);
                    flagLock2 = lock2.tryLock(10, TimeUnit.MICROSECONDS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    if (flagLock1) {
                        System.out.println(Thread.currentThread().getName() + " is locked.");
                        lock1.unlock();
                    } if (flagLock2) {
                        System.out.println(Thread.currentThread().getName() + " is locked.");
                        lock2.unlock();
                    }
                    if (flagLock1 && flagLock2) {
                        break;
                    }
                }
            }

//            lock2.lock();
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
//            System.out.println("Thread2, lock2");
//            lock1.lock();
//            System.out.println("Thread2, lock1");
//            lock1.unlock();
//            lock2.unlock();

//            synchronized (lock2) {
//                try {
//                    Thread.sleep(10);
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                }
//                System.out.println("Thread2, lock2");
//
//                synchronized (lock1) {
//                    System.out.println("Thread2, lock1");
//                }
//            }
//            System.out.println("t2 start");
        }, "Shyam");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("main thread end");
    }
}
