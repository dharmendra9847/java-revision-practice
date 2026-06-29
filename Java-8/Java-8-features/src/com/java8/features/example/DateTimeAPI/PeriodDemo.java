package com.java8.features.example.DateTimeAPI;

import java.time.LocalDate;
import java.time.Period;

public class PeriodDemo {

    public static void main(String[] args) {

//        Period period = Period.between(localDate, localDate.plusDays(1));

        LocalDate now = LocalDate.now();
        LocalDate then = LocalDate.of(1990, 5, 13);
        Period period = Period.between(now, then);
        System.out.println(period);
    }
}
