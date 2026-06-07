package com.multithreading.locks.example;

public class MainThread {
    static void main(String[] args) {

        BankAccount1 bankAccount = new BankAccount1();

        Runnable task = new Runnable() {
            @Override
            public void run() {
                bankAccount.withdraw(100);
            }
        };

        Thread t1 = new Thread(task, "Raju");
        Thread t2 = new Thread(task, "Kajal");

        t1.start();
        t2.start();
    }
}
