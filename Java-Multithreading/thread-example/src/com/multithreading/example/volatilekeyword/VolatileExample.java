package com.multithreading.example.volatilekeyword;

class SharedResource {
    private volatile boolean flag = false;

    // for writer
    public void setFlagTrue() {
        System.out.println("Writer thread made the flag true!");
        flag = true;
    }

    // for reader
    public void printIfFlagTrue() {
        while (!flag) {
            // do nothing
        }
        System.out.println("Flag is true!");
    }
}

public class VolatileExample {

    static void main(String[] args) {

        SharedResource resource = new SharedResource();

        Thread writerThread = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            resource.setFlagTrue();
        });

        // LAMBDA
        Thread readerThread = new Thread(() -> resource.printIfFlagTrue());

        // METHOD REFERENCE
//        Thread writerThread = new Thread(resource::setFlagTrue);
//        Thread readerThread = new Thread(resource::printIfFlagTrue);

        writerThread.start();
        readerThread.start();
    }
}
