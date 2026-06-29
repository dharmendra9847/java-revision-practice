package com.java8.features.example.DateTimeAPI;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class DurationDemo {

    public static void main(String[] args) {

        Instant start = Instant.now();

        int sum = 0;
        for (int i = 0; i < 100000; i++) {
            sum += i + 1;
        }
        System.out.println("sum = " + sum);

        Instant end = Instant.now();

        Duration duration = Duration.between(start, end);
        System.out.println(duration);

        Duration duration1 = Duration.of(1, ChronoUnit.SECONDS);
        System.out.println(duration1);

        System.out.println(duration.toDays());

        int compareTo = duration.compareTo(duration1);
        System.out.println(compareTo);
    }
}
