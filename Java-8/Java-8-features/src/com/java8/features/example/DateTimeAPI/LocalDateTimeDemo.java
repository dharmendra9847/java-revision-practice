package com.java8.features.example.DateTimeAPI;

import java.time.LocalDateTime;
import java.time.temporal.ChronoField;

public class LocalDateTimeDemo {

    public static void main(String[] args) {

        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);

        System.out.println(now.get(ChronoField.YEAR));
        System.out.println(now.get(ChronoField.MONTH_OF_YEAR));
        System.out.println(now.get(ChronoField.DAY_OF_MONTH));
        System.out.println(now.get(ChronoField.HOUR_OF_DAY));

        LocalDateTime parse = LocalDateTime.parse("2026-06-21T11:02:35");
        System.out.println(parse);
    }
}
