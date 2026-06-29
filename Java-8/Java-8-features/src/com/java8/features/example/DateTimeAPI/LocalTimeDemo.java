package com.java8.features.example.DateTimeAPI;

import java.time.LocalTime;

public class LocalTimeDemo {

    public static void main(String[] args) {

        LocalTime now = LocalTime.now();
        System.out.println(now);
        System.out.println(now.getHour());
        System.out.println(now.getMinute());
        System.out.println(now.getSecond());
        System.out.println(now.getNano());

        LocalTime customTime = LocalTime.of(14, 30);
//        String timeInString = "15:30:45";
//        LocalTime parseTime = LocalTime.parse(timeInString);

        LocalTime parseTime = LocalTime.parse("15:30:45");
        System.out.println("Parse Time : " + parseTime);

        LocalTime beforeTwoHour = now.minusHours(2);
        System.out.println("Before Two Hour : " + beforeTwoHour);

        if (now.isBefore(beforeTwoHour)) {
            System.out.println("Before Two Hour : " + now);
        }
    }
}
