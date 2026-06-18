package com.collectionframework.iteratingcollectionframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class InteratingDemo {
    static void main(String[] args) {

        List<String> usersList = new ArrayList<>();
        usersList.add("Alice");
        usersList.add("Bob");
        usersList.add("Charlie");
        usersList.add("David");
        usersList.add("John");

        // List<User> userList = getFromDatabase();
        // usersList.get(0);
        // usersList.remove(1);

        // 1. Using For Loop
        System.out.println("\n=== Using For Loop ===");
        for (int i = 0; i < usersList.size(); i++) {
            System.out.println(usersList.get(i));
        }

        // 2. Using For Each Loop or Enhance For Loop
        System.out.println("\n=== Using Enhance For Loop ===");
        for (String user : usersList) {
            System.out.println(user);
        }

        // 3. Using Iterator
        System.out.println("\n=== Using ITERATOR ===");
        Iterator<String> iterator = usersList.iterator();
        while (iterator.hasNext()) {
            //System.out.println(iterator.next());
//            if (iterator.next().equals("Charlie")) {
//                iterator.remove();
//            }

            String user = iterator.next(); // Call next() ONLY ONCE here

            System.out.println(user);

            if (user.equals("Charlie")) {
                iterator.remove(); // Safely removes "Charlie" from the underlying list
            }
        }

        // 4. modern way to do this using Java 8+ Lambdas
        System.out.println("\n=== Using LAMBDAS ===");
        usersList.forEach(user -> System.out.println(user));

        System.out.println("\n=== Using LAMBDAS ===");
        // Or even shorter using a method reference:
        usersList.forEach(System.out::println);
    }
}
