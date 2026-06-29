package com.java8.features.example.DateTimeAPI;

import java.time.LocalDate;

public class LocalDateDemo {

    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        System.out.println("Today : " + today);
        System.out.println("Year : " + today.getYear());
        System.out.println("Month : " + today.getMonth());
        System.out.println("Day of Week : " + today.getDayOfWeek());
        System.out.println("Day of Month : " + today.getDayOfMonth());
        System.out.println("Day of Year : " + today.getDayOfYear());

        today = today.plusDays(1);
        System.out.println("NextDay : " + today);

        today = today.plusMonths(1);
        System.out.println("NextMonth : " + today);

        today = today.plusYears(1);
        System.out.println("NextYear : " + today);

        today = today.plusWeeks(1);
        System.out.println("NextWeek : " + today);

        LocalDate yesterday = today.minusDays(1);
        System.out.println(yesterday);

        LocalDate customDate = LocalDate.of(1789, 5, 7);
        System.out.println(customDate);

        if (today.isAfter(yesterday)) {
            System.out.println("Ha Bhai, Yesterday is before yesterday!");
        }
    }
}
