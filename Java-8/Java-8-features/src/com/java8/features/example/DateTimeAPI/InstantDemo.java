package com.java8.features.example.DateTimeAPI;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class InstantDemo {

    public static void main(String[] args) {

        long currentTimeMillis = System.currentTimeMillis();
        System.out.println(currentTimeMillis);

        Instant now = Instant.now();
        System.out.println(now);

        System.out.println(now.getEpochSecond());
        System.out.println(now.getNano());

        ZonedDateTime zonedDateTime = now.atZone(ZoneId.of("America/Los_Angeles"));
        System.out.println(zonedDateTime);
    }
}
