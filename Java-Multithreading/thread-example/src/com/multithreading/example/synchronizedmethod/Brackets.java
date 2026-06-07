package com.multithreading.example.synchronizedmethod;

public class Brackets {

    public synchronized void generate() {
        for (int i = 0; i < 20; i++) {
            if (i <= 10) {
                System.out.print('[');
            } else  {
                System.out.print(']');
            }
        }
        System.out.println();
    }
}
