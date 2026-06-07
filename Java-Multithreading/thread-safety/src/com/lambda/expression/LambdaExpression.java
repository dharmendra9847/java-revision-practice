package com.lambda.expression;

public class LambdaExpression {

    static void main(String[] args) {

//        Runnable runnable = new Runnable() {
//            @Override
//            public void run() {
//                System.out.println("Hello World");
//            }
//        };

        // FIRST WAY TO CREATE LAMBDA EXPRESSION
//        Runnable runnable = () -> System.out.println("Hello World");
//        Thread thread = new Thread(runnable);
//        thread.start();

        // SECOND WAY TO CREATE LAMBDA EXPRESSION
//        Thread thread1 = new Thread(() -> {
//            for(int i = 0; i < 10; i++) {
//                System.out.println("Hello World");
//            }
//        });
//        thread1.start();

        // NORMAL
//        BioStudent bioStudent = new BioStudent();
//        String bio = bioStudent.bio("Ram");
//        System.out.println(bio);

        // LAMBDA EXPRESSION
//        Student bioStudent = new Student(){
//            @Override
//            public String bio(String name) {
//                return name + " is BioStudent";
//            }
//        };
//        String bio = bioStudent.bio("Ram");
//        System.out.println(bio);

        // Third WAY TO CREATE LAMBDA EXPRESSION
        Student engStudent = (name) -> name + " is Engineering Student!";
        System.out.println(engStudent.bio("Raju"));
    }
}
