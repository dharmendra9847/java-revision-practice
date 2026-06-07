package com.multithreading.threadlifecycle.example;

public class MyThread extends Thread{
    @Override
    public void run(){
        for(int i=0;i<1;i++){

            // 3. RUNNING
            System.out.println("MyThread : " + "RUNNING");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
