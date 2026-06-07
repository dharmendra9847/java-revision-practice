package com.multithreading.example.synchronizedmethod;

public class MainSynchronized {

    static void main(String[] args) {

        Brackets brackets = new Brackets();
        //brackets.generate();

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
