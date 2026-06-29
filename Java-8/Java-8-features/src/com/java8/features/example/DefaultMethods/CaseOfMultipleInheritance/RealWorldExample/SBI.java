package com.java8.features.example.DefaultMethods.CaseOfMultipleInheritance.RealWorldExample;

interface SBI {
    default void sendSMS() {
        System.out.println("SMS from SBI");
    }
}
