package com.java8.features.example.FunctionalInterface;

@FunctionalInterface
public interface MyFunctionalInterface {
    public void sayHello(); // Only one abstract method is allowed
//    public void sayBye(); // this is not allow

    default void sayBye() {
        System.out.println("Bye");
    }

    static void print() {
        System.out.println("Static Method");
    }
}
