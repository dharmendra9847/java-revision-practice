package com.map.implementation.example.enummap;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

public class EnumMapDemo {

    static void main(String[] args) {

        // Array of size same as enum
        // [_,_,_,_,_,_,"GYM"]
        // No Hashing
        // Ordinal / index is used
        // FASTER THAN HashMap
        // MEMORY EFFICIENT

        Map<Day, String> map = new EnumMap<>(Day.class);
        System.out.println(map);

        System.out.println(Arrays.toString(Day.values()));
        map.put(Day.SUNDAY, "GYM");
        System.out.println(map.get(Day.SUNDAY));

        System.out.println(Day.THURSDAY.equals(map.get(Day.SUNDAY)));
        System.out.println(Day.THURSDAY.ordinal()); // 3

        System.out.println(Day.MONDAY.ordinal());
    }
}

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}
