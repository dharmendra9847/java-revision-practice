package com.java8.features.example.uselambdaexpression.usinglambdaexpression;

public class LambdaExpressionDemo {

    public static void main(String[] args) {

        BankEmployee cashier = () -> System.out.println("Cashier, checked balance!");
        cashier.checkBalance();

        BankEmployee manager = () -> System.out.println("Manager, managed bank balance!");
        manager.checkBalance();
    }
}
