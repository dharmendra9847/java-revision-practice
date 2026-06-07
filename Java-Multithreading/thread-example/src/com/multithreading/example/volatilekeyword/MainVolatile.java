package com.multithreading.example.volatilekeyword;

public class MainVolatile {

    public volatile static int flag = 0;

    static void main() {

        new Thread(() -> {
            int i = 0;
            while (true) {
                if (flag == 0) {
                    System.out.println(i + " : Running...");
                    i++;
                }
                //System.out.println("Thread-1 stopped.");
            }
        }).start();

        new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            flag = 1;
            System.out.println(
                    "The value of flag updated, and Thread-1 stopped."
            );
        }).start();
    }
}
