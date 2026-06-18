package com.map.implementation.example.lrucache;

public class LRUCacheDemo {

    static void main(String[] args) {

        // 3 entries, when it comes 4th entry so leastRecently used entry removed
        LRUCacheLogic<String, Integer> studentMap = new LRUCacheLogic(3);
        studentMap.put("Dharmendra", 92);
        studentMap.put("Alice", 89);
        studentMap.put("Bob", 91);

        studentMap.get("Dharmendra"); // Alice removed
        studentMap.put("Alice", 100);

        studentMap.put("Dave", 87);

        studentMap.get("Dharmendra"); // NO CHANGE

        System.out.println(studentMap);
    }
}
