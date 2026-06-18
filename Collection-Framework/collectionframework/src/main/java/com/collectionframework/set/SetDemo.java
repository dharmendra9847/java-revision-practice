package com.collectionframework.set;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {

        Set<String> roles = new HashSet<>();
        roles.add("admin");
        roles.add("user");
        roles.add("manager");

        for(String role : roles){
            System.out.println("ROELS: " + role);
        }
    }
}
