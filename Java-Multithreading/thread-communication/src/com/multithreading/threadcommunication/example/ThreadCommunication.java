package com.multithreading.threadcommunication.example;

public class ThreadCommunication {

    static void main(String[] args) {

        SharedResource resource = new SharedResource();

        new Thread(new Producer(resource)).start();
        new Thread(new Consumer(resource)).start();
    }
}
