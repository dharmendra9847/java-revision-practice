package com.collectionframework.map;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {

    static void main() {

        Map<Integer,String> userMap = new HashMap<>();
        userMap.put(1,"Alice");
        userMap.put(2,"bob");
        userMap.put(3,"charlie");
        userMap.put(4,"deo");
        userMap.put(5,"elan");

        System.out.println("\n=== ALL USERS MAP ===");
        System.out.println("userMap: " + userMap);

        System.out.println("\n=== ALL USERS MAP ===");
        for (Map.Entry<Integer,String> entry : userMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
