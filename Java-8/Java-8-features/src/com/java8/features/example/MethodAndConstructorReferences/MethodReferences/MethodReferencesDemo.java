package com.java8.features.example.MethodAndConstructorReferences.MethodReferences;

import java.util.Arrays;
import java.util.List;

public class MethodReferencesDemo {

    public static void main(String[] args) {

        MethodReferencesDemo methodReferencesDemo = new MethodReferencesDemo();
        List<String> students = Arrays.asList("Alice", "Charlie", "Bob");
        students.forEach(System.out::println);
        students.forEach(methodReferencesDemo::print);
    }

    public void print(String str) {
        System.out.println("Print method call : " + str);
    }
}
