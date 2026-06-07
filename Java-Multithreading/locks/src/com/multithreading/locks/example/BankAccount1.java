package com.multithreading.locks.example;

public class BankAccount1 {

    private int balance = 1000;

    public synchronized void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + " : Attempting to Withdrawing : " + amount);
        if (balance >= amount){
            System.out.println(Thread.currentThread().getName() + " : Proceeding with Withdrawn : " + amount);
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " : Sleeping interrupted" + e.getMessage());
            }
        } else {
            System.out.println(Thread.currentThread().getName() + " : Not enough balance");
        }
        balance -= amount;
        System.out.println(Thread.currentThread().getName() + " : Completed Withdrawn : " + amount + " , Remaining balance : " + balance);
    }
}
