package com.java8.features.example.Optional.BeforeOptional;

public class BeforeOptionalDemo {

    public static void main(String[] args) {

//        String name = getName(1);
        String name = getName(2);

        // Manual Handle nullPointerException
        if (name != null) {
            System.out.println(name.toUpperCase());
        }

    }

    private static String getName(int id) {
        // get id from db
//        return "Ram";
        return null;
    }
}
