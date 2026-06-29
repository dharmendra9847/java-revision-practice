package com.java8.features.example.FunctionalInterface.InheritanceInFunctionInterface;

@FunctionalInterface
public interface Child extends Parent {
//    void sayHello(); // Only abstract method inherit from parent
//    void sayBye(); // Not Allow

    // Equivalent Anonymous Class:
//    Child child = new Child() {
//
//        @Override
//        public void sayHello() {
//            System.out.println("Hello");
//        }
//    };

    // Lambda Implementation
//    Child child = () -> {
//        System.out.println("Hello");
//    };

    Child child = () -> System.out.println("Hello");

    default void sayBye() {
        System.out.println("Bye, Default Method!");
    }

    static void sayGoodBye() {
        System.out.println("Good Bye, Static Method!");
    }
}
