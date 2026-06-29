package com.java8.lambdaexpression.example.createthreadusinglambda;

public class MainLambdaThread {
    static void main(String[] args) {

//        Thread thread = new Thread() {
//            @Override
//            public void run() {
//                System.out.println(Thread.currentThread().getName() + " : Statement-01");
//            }
//        };
//        thread.setName("Raju");
//        thread.start();

        Thread thread = new Thread(() -> {
            System.out.println(Thread.currentThread().getName() + " : Statement-01");
        },"Ram");
        thread.start();

        new Thread(() -> {
            System.out.println(Thread.currentThread().getName() + " : Statement-02");
        },"Shyam").start();

        new Thread(() -> System.out.println(Thread.currentThread().getName() + " : Statement-03\n"),"Ramu").start();

        new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " : Statement-0" + i);
            }
            //System.out.println(Thread.currentThread().getName() + " : Statement-03");
        },"Manoj").start();
    }
}
