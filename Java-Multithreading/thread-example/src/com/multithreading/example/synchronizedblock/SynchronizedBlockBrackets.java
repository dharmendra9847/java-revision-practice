package com.multithreading.example.synchronizedblock;

public class SynchronizedBlockBrackets {

    public synchronized void generate() {
        for (int i = 0; i < 20; i++) {
            if (i <= 10) {
                System.out.print('[');
            } else {
                System.out.print(']');
            }
        }
        System.out.println();

        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }


    public void create() {
        synchronized(this){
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
}
