package com.java8.features.example.DefaultMethods.CaseOfMultipleInheritance.RealWorldExample;

class PaymentGateway implements SBI, HDFC {
    @Override
    public void sendSMS() {
        SBI.super.sendSMS();
        HDFC.super.sendSMS();
    }
}

public class PaymentGatewayDemo {
    public static void main(String[] args) {
        PaymentGateway paymentGateway = new PaymentGateway();
        paymentGateway.sendSMS();
    }
}


