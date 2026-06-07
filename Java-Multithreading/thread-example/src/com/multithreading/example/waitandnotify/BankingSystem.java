package com.multithreading.example.waitandnotify;

public class BankingSystem {

    private int balance = 0;
    public synchronized void withdraw(int amount) {

        System.out.println(
                Thread.currentThread().getName()
                        + " wants to withdraw: $" + amount
        );

        while (balance < amount) {
            System.out.println(
                    "Insufficient balance. Waiting for deposit..."
            );
            try {
                wait(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        balance -= amount;
        System.out.println(
                "Withdraw successful. Current balance: $" + balance
        );
    }

    public void deposit(int amount) {

        synchronized (this) {

            if (amount <= 0) {

                System.out.println(
                        "Invalid deposit amount!"
                );

            }

            balance += amount;

            System.out.println(
                    Thread.currentThread().getName()
                            + " deposited: $" + amount
            );

            System.out.println(
                    "Updated balance: $" + balance
            );

            notify();
        }
    }
}
