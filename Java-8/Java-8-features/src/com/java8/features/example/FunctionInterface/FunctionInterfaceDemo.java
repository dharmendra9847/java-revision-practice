package com.java8.features.example.FunctionInterface;

import com.java8.features.example.usecomparatorusinglambdaexpression.Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class FunctionInterfaceDemo {

    public static void main(String[] args) {

//        Function<String, Integer> function = x -> x.length();
//        System.out.println(function.apply("Ram"));

        Function<String, String> function1 = x -> x.substring(0,3);
//        System.out.println(function1.apply("Charlie"));

        Function<List<Student>, List<Student>> studentsWithVIPAsPrefix = li -> {
            List<Student> students = new ArrayList<>();
            for (Student s : li) {
                if (function1.apply(s.getName()).equalsIgnoreCase("vip")) {
                    students.add(s);
                }
            }
            return students;
        };

        Student student1 = new Student("Vipul", 21);
        Student student2 = new Student("Jack", 12);
        Student student3 = new Student("Viprav", 23);

        List<Student> students = Arrays.asList(student1, student2, student3);
        List<Student> studentList = studentsWithVIPAsPrefix.apply(students);
        System.out.println(studentList);
    }

    private static class Student {
        private String name;
        private int age;

        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    '}';
        }
    }
}
