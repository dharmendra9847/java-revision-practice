package com.multithreading.locks.example.lock;

public class LockMainThread {
    static void main(String[] args) {

        BankAccount2 sbi = new BankAccount2();

        Runnable task = () -> sbi.withdraw(100);

        Thread t1 = new Thread(task, "Raju");
        Thread t2 = new Thread(task, "Kajal");

        t1.start();
        t2.start();
    }
}
