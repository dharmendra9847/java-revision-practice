package com.java8.features.example.DefaultMethods.CaseOfMultipleInheritance.RealWorldExample;

interface HDFC {
    default void sendSMS() {
        System.out.println("SMS from HDFC");
    }
}
