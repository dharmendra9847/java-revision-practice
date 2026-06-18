package com.comparable.example;

import java.util.ArrayList;

public class ComparableDemo {

    public static void main(String[] args) { // Added 'public' here

        // --- 1. Integer Natural Sorting ---
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(89);
        numbers.add(600);
        numbers.add(30);
        numbers.add(300);
        numbers.add(400);
        numbers.add(100);
        numbers.add(500);

        numbers.sort(null);

        System.out.println("=== Sorted Integers ===");
        System.out.println(numbers);
        System.out.println(); // Blank line for spacing


        // --- 2. Student GPA Sorting ---
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student("Charlie", 3.9));
        list.add(new Student("Emma", 4.6));
        list.add(new Student("Alice", 3.5));
        list.add(new Student("Daniel", 3.5));
        list.add(new Student("Bob", 4.7));

        list.sort(null); // Sorts based on Student's compareTo()

        System.out.println("=== Sorted Students (By GPA Ascending) ===");
        // Print each student on a new line for readable formatting
        for (Student student : list) {
            System.out.println(student);
        }
    }
}