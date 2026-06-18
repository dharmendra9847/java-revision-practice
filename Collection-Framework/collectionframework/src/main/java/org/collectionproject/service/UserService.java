package org.collectionproject.service;

import org.collectionproject.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    // Mocked Database holding all user records
    private List<User> database = new ArrayList<>();

    public void addUser(User user) {
        database.add(user);
    }

    public List<User> getAllUsersInDatabase() {
        return database;
    }

    /**
     * Requirement 1: Remove inactive users from the system
     * Using removeIf() is the safest and cleanest way to modify a collection in-place.
     */
    public void removeInactiveUsers() {
        database.removeIf(user -> !user.isActive());
    }

    /**
     * Requirement 2: List all active users
     * We filter the database and return a new list containing only active users.
     */
    public List<User> getActiveUsers() {
        List<User> activeUsers = new ArrayList<>();
        for (User user : database) {
            if (user.isActive()) {
                activeUsers.add(user);
            }
        }
        return activeUsers;
    }

    /**
     * Requirement 3: Count users per role
     * Uses a Map where the Key is the role name, and the Value is the count.
     */
    public Map<String, Integer> countUsersPerRole() {
        Map<String, Integer> roleCounts = new HashMap<>();

        for (User user : database) {
            for (String role : user.getRoles()) {
                // If the role exists, increment it; otherwise, start at 1
                roleCounts.put(role, roleCounts.getOrDefault(role, 0) + 1);
            }
        }
        return roleCounts;
    }
}
