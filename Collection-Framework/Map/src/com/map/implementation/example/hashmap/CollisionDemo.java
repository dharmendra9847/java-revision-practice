package com.map.implementation.example.hashmap;

public class CollisionDemo {

    static void main(String[] args) {

        System.out.println(simpleHash("ABC"));
        System.out.println(simpleHash("CBA"));
    }

    public static int simpleHash(String key) {
        int sum = 0;
        for (char c : key.toCharArray()) {
            sum += c;
        }
        return sum % 10;
    }
}
