package com.java8.features.example.FunctionalInterface;

import com.java8.features.example.FunctionalInterface.InheritanceInFunctionInterface.Child;

import static com.java8.features.example.FunctionalInterface.InheritanceInFunctionInterface.Child.child;

public class FunctionalInterfaceDemo {

    public static void main(String[] args) {

        child.sayHello();
        child.sayBye();

        Child.sayGoodBye();

    }
}
