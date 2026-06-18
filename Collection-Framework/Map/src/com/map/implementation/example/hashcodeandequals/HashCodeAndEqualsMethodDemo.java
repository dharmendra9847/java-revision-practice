package com.map.implementation.example.hashcodeandequals;

import java.util.HashMap;

public class HashCodeAndEqualsMethodDemo {

    static void main(String[] args) {

        HashMap<Student, String> map = new HashMap<>();

        Student student1 = new Student("Alice", 23);
        Student student2 = new Student("Charlie", 19);
        Student student3 = new Student("Bob", 34);
        Student student4 = new Student("Charlie", 19);

        map.put(student1, "CSE");           // hashcode --> index
        map.put(student2, "CIVIL");         // hashcode --> index
        map.put(student3, "MECHANICAL");    // hashcode --> index
        map.put(student4, "SOFTWARE");      // hashcode --> index

        System.out.println("\nHashMap Size of Map: " + map.size());

        System.out.println("\n=== Department of Students ===");
        System.out.println("Value of student1: " + map.get(student1));
        System.out.println("Value of student2: " + map.get(student2));
        System.out.println("Value of student3: " + map.get(student3));
        System.out.println("Value of student4: " + map.get(student4));

        System.out.println("\n=== Student Details ===");
        System.out.println(student1);
        System.out.println(student2);
        System.out.println(student3);
        System.out.println(student4);

        HashMap<String, Integer> map1 = new HashMap<>();
        map1.put("Shubham", 90);    // hashcode1 --> index1
        map1.put("Neha", 82);       // hashcode2 --> index2
        map1.put("Shubham", 89);    // hashcode1 --> index1 --> equals() --> replace
        System.out.println("\nHashMap Size of Map-1: " + map1.size());
    }
}
