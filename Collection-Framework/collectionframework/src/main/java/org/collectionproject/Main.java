package org.collectionproject;

import org.collectionproject.model.User;
import org.collectionproject.service.UserService;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();

        // 1. Mocking the Database Seed Data
        userService.addUser(new User("1", "Alice", true, Set.of("Admin", "Developer")));
        userService.addUser(new User("2", "Bob", false, Set.of("Developer"))); // Inactive
        userService.addUser(new User("3", "Charlie", true, Set.of("Developer", "QA")));
        userService.addUser(new User("4", "David", true, Set.of("QA")));
        userService.addUser(new User("5", "Eve", false, Set.of("Admin"))); // Inactive

        System.out.println("--- Initial Database State ---");
        userService.getAllUsersInDatabase().forEach(System.out::println);

        // 2. List all active users
        System.out.println("\n--- Listing Active Users ---");
        List<User> activeUsers = userService.getActiveUsers();
        activeUsers.forEach(System.out::println);

        // 3. Count users per role (Calculated before removing inactive users)
        System.out.println("\n--- Count Users Per Role (Total Database) ---");
        Map<String, Integer> roleCounts = userService.countUsersPerRole();
        roleCounts.forEach((role, count) -> System.out.println(role + ": " + count));

        // 4. Remove inactive users
        System.out.println("\n--- Removing Inactive Users ---");
        userService.removeInactiveUsers();

        System.out.println("\n--- Database State After Cleanup ---");
        userService.getAllUsersInDatabase().forEach(System.out::println);
    }
}