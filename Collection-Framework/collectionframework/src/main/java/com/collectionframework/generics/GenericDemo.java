package com.collectionframework.generics;

import java.util.ArrayList;
import java.util.List;

public class GenericDemo {
    public static void main(String[] args) {

        // WITHOUT GENERIC
        // Works, but unsafe. It accepts Strings AND Integers together.
        List users = new ArrayList();
        users.add("admin");
        users.add("user");
        users.add("Alice");
        users.add("Bob");
        users.add(1000);
        users.add("Carl");

        System.out.println("\n=== ALL USERS (WITHOUT GENERICS) ===");
        for (Object user : users) {
            System.out.println(user);
        }

        // WITH GENERIC
        // Safe. The compiler ensures ONLY Strings can enter this list.
        List<String> usersList = new ArrayList<>();
        usersList.add("admin");
        usersList.add("user");
        usersList.add("Alice");
        usersList.add("Bob");
        //usersList.add(1000); // ❌ Compile-time Error: incompatible types: int cannot be converted to String

        // Fixed: Turned 1000 into a String so it compiles
        //usersList.add(String.valueOf(1000));
        usersList.add("1000");

        usersList.add("Carl");

        System.out.println("\n=== ALL USERS (WITH GENERICS) ===");

        System.out.println("\n=== ALL USERS ===");
        for (String user : usersList) {
            // No manual type-casting needed here!
            System.out.println(user);
        }
    }
}
