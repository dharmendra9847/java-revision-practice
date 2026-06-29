package com.java8.features.example.MethodAndConstructorReferences.ConstructorReferences;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConstructorReferencesDemo {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
//        List<Student> studentList = names.stream().map(x -> new Student(x)).collect(Collectors.toList());
//        List<Student> studentList = names.stream().map(Student::new).collect(Collectors.toList());
        List<Student> studentList = names.stream().map(Student::new).toList();
    }
}
