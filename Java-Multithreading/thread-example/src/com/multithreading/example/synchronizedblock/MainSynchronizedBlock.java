package com.multithreading.example.synchronizedblock;

public class MainSynchronizedBlock {

    static void main(String[] args) {

        SynchronizedBlockBrackets brackets = new SynchronizedBlockBrackets();

        new Thread(() -> {
            long startedTime = System.currentTimeMillis();
            for (int i = 0; i < 5; i++) {
                brackets.generate();
            }
            long endTime = System.currentTimeMillis();
            System.out.println("\nTotal Execution Time Taken by Thread-1: " + (endTime - startedTime) + "ms\n");
        }).start();

        new Thread(() -> {
            long startedTime = System.currentTimeMillis();
            for (int i = 0; i < 5; i++) {
                brackets.generate();
            }
            long endTime = System.currentTimeMillis();
            System.out.println("\nTotal Execution Time Taken by Thread-2: " + (endTime - startedTime) + "ms\n");
        }).start();
    }
}
