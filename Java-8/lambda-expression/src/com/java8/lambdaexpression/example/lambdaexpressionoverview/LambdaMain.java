package com.java8.lambdaexpression.example.lambdaexpressionoverview;

public class LambdaMain {
    public static void main(String[] args) {

        // Anonymous new Lambda() can be replaced with lambda
        Lambda lambda1 = new Lambda() {
            @Override
            public void demo() {
                System.out.println("Anonymous : Statement-01");
            }
        };
        lambda1.demo();

        // Replaced with LAMBDA EXPRESSION
        Lambda lambda2 = () -> System.out.println("Lambda : Statement-02");
        lambda2.demo();
    }
}
