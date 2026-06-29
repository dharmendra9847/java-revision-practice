package com.java8.features.example.uselambdaexpression.LocalVariableInLambdaExp;

public class LocalVariableInLambdaExp {

//    public static void main(String[] args) {
//
//        doSomeThing();
//    }

//    private static void doSomeThing() {
//        AtomicInteger a = new AtomicInteger(5); // AtomicInteger
//        int a = 3; // Local Variable
//        Employee employee = () -> {
//            a = 7; // Variable used in lambda expression should be final or effectively final
//            a.set(7); // (Convert to Atomic)
//            return 1000;
//        };
//    }

//    int a = 3; // Instance Variable
//    private void doSomeThing() {
//        Employee employee = () -> {
//            a = 7;
//            return 5000;
//        };
//
//        System.out.println(employee.getSalary());
//    }

    // Lambda Expression
    Employee employee1 = () -> {
        int x = 2; // Local Variable
        System.out.println("x = " + x);
        return 8000;
    };

    // Anonymous Inner Class
    Employee employee2 = new Employee() {

        int x = 2; // Instance Variable

        @Override
        public Integer getSalary() {
            System.out.println(this.x);
            return 8000;
        }
    };
}
