package com.multithreading.threadlifecycle.example.vehicles;

public class Car extends Vehicle implements Runnable {

    public Car(String name, String color) {
        super(name, color);
    }

    @Override
    public void run() {
        System.out.println("Car is running");
    }
}
