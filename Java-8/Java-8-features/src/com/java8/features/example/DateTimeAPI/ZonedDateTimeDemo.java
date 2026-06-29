package com.java8.features.example.DateTimeAPI;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;

public class ZonedDateTimeDemo {

    public static void main(String[] args) {

        ZonedDateTime now = ZonedDateTime.now();
        System.out.println(now);

        Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();
        System.out.println(availableZoneIds);
        availableZoneIds.forEach(System.out::println);

        System.out.println("getZone : " + now.getZone());
        System.out.println("getOffset : " + now.getOffset());

        ZonedDateTime indiaTime = ZonedDateTime.now();
        System.out.println("Current time in India : " + indiaTime);

        ZonedDateTime newYorkTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        System.out.println("Current time in New York : " + newYorkTime);
    }
}
