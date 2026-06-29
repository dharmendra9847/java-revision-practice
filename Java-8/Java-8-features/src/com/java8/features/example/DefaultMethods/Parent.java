package com.java8.features.example.DefaultMethods;

public interface Parent {

    default void defaultMethod() {
        System.out.println("Parent, Default Method!");
    }
}
