package com.multithreading.locks.example.lock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount2 {

    private int balance = 1000;

    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + " : Attempting to Withdrawing : " + amount);
        try {
//            lock.lock();
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)){
                if(balance >= amount){
                    try {
                        System.out.println(Thread.currentThread().getName() + " : Proceeding Withdrawn : " + amount + " , Balance : " + balance);
                        Thread.sleep(10000);
                    } catch (InterruptedException e) {
                        System.out.println(Thread.currentThread().getName() + " : Interrupted");
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println(Thread.currentThread().getName() + " : Not enough balance");
                }
                balance -= amount;
                System.out.println(Thread.currentThread().getName() + " : Completed Withdrawn : " + amount + " , Remaining balance : " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() + " : Could not acquire lock, will try again later");
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " : Interrupted " + e.getMessage());
        }
        if (Thread.currentThread().isInterrupted()) {
            System.out.println(Thread.currentThread().getName() + " : Interrupted");
        }
    }
}
