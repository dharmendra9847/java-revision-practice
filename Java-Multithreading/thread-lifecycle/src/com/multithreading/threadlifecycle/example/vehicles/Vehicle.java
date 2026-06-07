package com.multithreading.threadlifecycle.example.vehicles;

public class Vehicle {
    private String name;
    private String color;

    public Vehicle(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public String displayVehicleInfo(){
        return "Vehicle Name: " + this.name + ", Vehicle color: " + this.color;
    }
}
