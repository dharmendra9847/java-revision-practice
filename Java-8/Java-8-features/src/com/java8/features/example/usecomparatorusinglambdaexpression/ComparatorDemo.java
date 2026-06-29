package com.java8.features.example.usecomparatorusinglambdaexpression;

import java.util.*;

public class ComparatorDemo {

    public static void main(String[] args) {

//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//        Collections.sort(numbers);
//        numbers.forEach(System.out::println);

//        List<Integer> numbers = new ArrayList<>();
//        numbers.add(41);
//        numbers.add(12);
//        numbers.add(30);
//        numbers.add(54);
//        numbers.add(51);
//        numbers.add(60);
//
//        Collections.sort(numbers); // Ascending order
//        System.out.println(numbers);

        // Descending order
//        List<Integer> numbers = new ArrayList<>();
//        numbers.add(41);
//        numbers.add(12);
//        numbers.add(30);
//        numbers.add(54);
//        numbers.add(51);
//        numbers.add(60);

//        MyComparatorClass comparatorClass = new MyComparatorClass();
//        Collections.sort(numbers, comparatorClass);
//        Collections.sort(numbers, (a, b) -> b - a);
//        numbers.sort((a, b) -> b - a);
//        System.out.println(numbers);


        // Set sorting
//        Set<Integer> set = new TreeSet<>();
//        set.add(15);
//        set.add(2);
//        set.add(13);
//
//        System.out.println("Before manual sorting: " + set);
//
//        Set<Integer> set2 = new TreeSet<>((a, b) -> b - a);
//        set2.add(15);
//        set2.add(2);
//        set2.add(13);
//        set.addAll(set2);
//        System.out.println("After manual sorting: " + set2);

        // Map sorting
//        Map<Integer, String> map1 = new TreeMap<>();
//        map1.put(41, "Watermelon");
//        map1.put(22, "Banana");
//        map1.put(3, "Pineapple");
//        map1.put(1, "Apple");
//        map1.put(15, "Mango");
//
//        System.out.println("Before manual ASC/Natural sorting: \n" + map1);

//        Map<Integer, String> map2 = new TreeMap<>((a, b) -> b - a);
//        map2.put(41, "Watermelon");
//        map2.put(22, "Banana");
//        map2.put(3, "Pineapple");
//        map2.put(1, "Apple");
//        map2.put(15, "Mango");
//        System.out.println("After manual DSEC sorting: \n" + map2);

        // Sort custom object
        Student student1 = new Student(25, "Vipul");
        Student student2 = new Student(21, "Raju");
        Student student3 = new Student(23, "Akshit");

        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);

        students.sort((a, b) -> b.getId() - a.getId());
        students.forEach(System.out::println);
    }
}
