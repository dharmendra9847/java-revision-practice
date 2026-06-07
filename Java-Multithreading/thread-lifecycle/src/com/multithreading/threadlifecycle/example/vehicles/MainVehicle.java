package com.multithreading.threadlifecycle.example.vehicles;

public class MainVehicle {
    public static void main(String[] args) {

        Car car = new Car("BMW", "BMW");

        Thread carThread = new Thread(car);
        carThread.start();

        System.out.println("==== Car Info ===");
        String vehicleInfo = car.displayVehicleInfo();
        System.out.println(vehicleInfo);
    }
}
