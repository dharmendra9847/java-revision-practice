package com.java8.lambdaexpression.example;

import com.java8.lambdaexpression.example.createthreadusinglambda.LambdaThread;

public class LambdaExpressionMain {
    static void main() {

        LambdaThread lambdaThread = new LambdaThread() {
            @Override
            public void demo1() {
                System.out.println("Hello world!");
            }
        };
        lambdaThread.demo1();

        LambdaThread lambda = () -> System.out.println("Hello Lambda!");
        lambda.demo1();
    }
}
