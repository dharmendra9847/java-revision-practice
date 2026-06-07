package com.multithreading.example.staticsynchronization;

public class StaticBracket {

    //private final Object lock = "lock";

//    public void generate() {
//        synchronized (lock) {
//            for (int i = 0; i < 20; i++) {
//                if (i <= 10) {
//                    System.out.print('[');
//                } else {
//                    System.out.print(']');
//                }
//            }
//            System.out.println();
//        }
//    }

    public synchronized static void generate() {
        for (int i = 0; i < 20; i++) {
            if (i <= 10) {
                System.out.print('[');
            } else {
                System.out.print(']');
            }
        }
        System.out.println();
    }
}
