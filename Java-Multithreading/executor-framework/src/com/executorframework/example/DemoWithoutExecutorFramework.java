package com.executorframework.example;

public class DemoWithoutExecutorFramework {
    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();
//        for (int i = 0; i <10; i++) {
//            System.out.println(factorial(i));
//        }

        Thread[] threads = new Thread[9];
        for(int i = 1; i < 10; i++) {
            int finalI = i;
            threads[i- 1] = new Thread(() -> {
                long result = factorial(finalI);
                System.out.println(result);
            });
            threads[i- 1].start();
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Total execution time: " + (System.currentTimeMillis() - startTime));
    }

    public static int factorial(int n){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
