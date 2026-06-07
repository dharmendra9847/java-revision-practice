package com.multithreading.threadmethods;

public class MyThread extends Thread {

    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            String a = "";
            for (int j = 0; j < 10000; j++) {
//                System.out.println("hello");
            }
            //System.out.println(getName() + ": " + i);
            System.out.println(Thread.currentThread().getName() + " " + a +
                    " - Priority : " + Thread.currentThread().getPriority() +
                    " - Count : " + i);
            try {
                Thread.sleep(1000);
                Thread.yield();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        //System.out.println("My Thread is running...");
    }
}
