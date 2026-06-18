package org.collectionproject.model;

import java.util.Set;

public class User {
    private String id;
    private String name;
    private boolean isActive;
    private Set<String> roles; // Set ensures unique roles

    public User(String id, String name, boolean isActive, Set<String> roles) {
        this.id = id;
        this.name = name;
        this.isActive = isActive;
        this.roles = roles;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
    public Set<String> getRoles() { return roles; }

    @Override
    public String toString() {
        return "User{id='" + id + "', name='" + name + "', active=" + isActive + ", roles=" + roles + "}";
    }
}