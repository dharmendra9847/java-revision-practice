package com.multithreading.example.waitandnotify;

public class MainWaitAndNotify {

    static void main(String[] args) {

        BankingSystem account = new BankingSystem();

        new Thread(() -> {
                    account.withdraw(500);
                }, "Sita").start();

        new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            account.deposit(200);
        },"Ram").start();
    }
}
