package com.collectionframework.collectionproject.model;

import java.util.*;

public class UserManagementDemo {
    public static void main(String[] args) {
//        Set<String> user1Roles = new HashSet<>(Arrays.asList("ADMIN", "USER"));
//        User user1 = new User("Alice", true,  user1Roles);

        List<User> usersList = new ArrayList<>();
        usersList.add(new User("Alice", true,
                new HashSet<>(Arrays.asList("ADMIN", "USER"))));
        usersList.add(new User("Bob", false,
                new HashSet<>(Arrays.asList("USER"))));
        usersList.add(new User("Charlie", true,
                new HashSet<>(Arrays.asList("USER"))));
        usersList.add(new User("Deo", false,
                new HashSet<>(Arrays.asList("USER"))));


        // REMOVE INACTIVE USERS
        //System.out.println("\n=== REMOVE INACTIVE USERS ===");
//        Iterator<User> iterator = usersList.iterator();
//        while (iterator.hasNext()) {
//            if (!iterator.next().isActive()){
//                iterator.remove();
//            }
//        }

        // USE LAMBDA
        usersList.removeIf(user -> !user.isActive());

        // PRINT ACTIVE USERS
        System.out.println("\n=== ACTIVE USERS ===");
        for (User user : usersList) {
            System.out.println("ROLE: " + user.getRoles() + " : " + "NAME: " + user.getName());
        }

        // COUNT USERS PER ROLE
        Map<String, Integer> roleCount = new HashMap<>();
        for (User user : usersList) {
            for (String role : user.getRoles()) {
                roleCount.put(role, roleCount.getOrDefault(role, 0) + 1);
            }
        }

        System.out.println("\n=== COUNT USERS PER ROLE ===");
        for (Map.Entry<String, Integer> entry : roleCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
