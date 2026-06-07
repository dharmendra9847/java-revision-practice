package com.multithreading.example.staticsynchronization;

public class StaticSynchronizationMain {

    static void main(String[] args) {

        // FOR NON-STATIC
//        StaticBracket bracket1 = new StaticBracket();
//        StaticBracket bracket2 = new StaticBracket();
//
//        new Thread(() -> {
//            for (int i = 0; i < 5; i++) {
//                bracket1.generate();
//            }
//        }).start();
//
//        new Thread(() -> {
//            for (int i = 0; i < 5; i++) {
//                bracket2.generate();
//            }
//        }).start();

        // STATIC
        new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                StaticBracket.generate();
            }
        }).start();

        new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                StaticBracket.generate();
            }
        }).start();

    }
}
