package com.java8.features.example.DefaultMethods.CaseOfMultipleInheritance;

interface Raju {
    default void method() {
        System.out.println("Raju-Default method!");
    }
}

interface Sanju {
    default void method() {
        System.out.println("Sanju-Default method!");
    }
}

class Vinod implements Raju, Sanju {
    @Override
    public void method() {
        Raju.super.method();
        Sanju.super.method();
    }
}

public class MultipleInheritanceDemo {

    public static void main(String[] args) {

        Vinod vinod = new Vinod();
        vinod.method();
    }
}
