package com.java8.features.example.DateTimeAPI;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeFormatterDemo {

    public static void main(String[] args) {

        LocalDate now = LocalDate.now();
        System.out.println(now);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(dateTimeFormatter.format(now));

        String date = "25/12/1995";
        LocalDate parse = LocalDate.parse(date, dateTimeFormatter);
        System.out.println(parse);

        // y - year

        // M - month of year

        // d - day of month

        // H - hour of day (0-23)

        // h - hour of am/pm (1-12)

        // m - minute of hour

        // s - second of minute

        // S - fraction of second

        // a - am/pm marker

        // E - day of week

        // D - day of year

        // F - day of week in month

        // w - week of year

        // W - week of month

        // k - hour of day (1-24)

        // K - hour of am/pm (0-11)

        // z - time zone name

        // Z - time zone offset

        String dateTimeSting = "2023-04-24 10:30:45+05:30";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ssXXX");
        ZonedDateTime parse1 = ZonedDateTime.parse(dateTimeSting, formatter);
        System.out.println(parse1);
    }
}
