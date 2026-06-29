package com.java8.features.example.Optional.AfterOptional;

import java.util.Optional;

public class AfterOptionalDemo {

    public static void main(String[] args) {

//        String name = getName(1);
        Optional<String> name = getName(2);

        // Optional
        if (name.isPresent()) System.out.println(name);

        name.ifPresent(System.out::println);

        Optional<String> city = getCity(2);
        if (city.isPresent()) System.out.println(city);
        city.ifPresent(System.out::println);

        String cityToBeUsed = city.get();
        cityToBeUsed = city.isPresent() ? city.get() : "NA";
        cityToBeUsed = city.orElse("NA");
        cityToBeUsed = city.orElseGet(() -> "NA");
        cityToBeUsed = city.orElseThrow(() -> new NullPointerException()); // Constructor Reference
        cityToBeUsed = city.orElseThrow(NullPointerException::new); // Method Reference
        System.out.println(cityToBeUsed);

        Optional<String> email = getEmail(2);
//        Optional<String> optionalEmail = email.map(x -> x.toUpperCase());
//        System.out.println(optionalEmail.orElse("NA"));

        Optional<Integer> optionalEmail = email.map(x -> x.length());
        optionalEmail.ifPresent(System.out::println);
    }

    private static Optional<String> getName(int id) {
        // get id from db
        String name = "Ram";
        return Optional.of(name);
    }

    private static Optional<String> getCity(int id) {
        // get id from db
//        String city = null;
//        return Optional.ofNullable(city);
//        return Optional.empty();
        return Optional.of("Mumbai");
    }

    private static Optional<String> getEmail(int id) {
        // get id from db
//        return Optional.empty();
        return Optional.of("doe123@gmail.com");
    }
}
