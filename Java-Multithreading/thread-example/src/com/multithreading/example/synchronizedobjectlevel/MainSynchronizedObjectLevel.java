package com.multithreading.example.synchronizedobjectlevel;

public class MainSynchronizedObjectLevel {

    static void main(String[] args) {

        BracketsObjectLevel brackets = new BracketsObjectLevel();

        new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                brackets.generate();
            }
        }).start();

        new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                brackets.generate();
            }
        }).start();
    }
}
