package com.java8.features.example.Predicates;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicatesDemo {

    public static void main(String[] args) {

//        Predicate<Integer> predicate = x -> x > 100000;
//        System.out.println(predicate.test(200000));
//
//        int salary = 100000;
//        System.out.println(predicate.test(salary));
//
//        if(predicate.test(salary)){
//            System.out.println(predicate.test(salary));
//        }

//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//        int sum = numbers.stream().filter(n -> n % 2 == 0).mapToInt(n -> n).sum();
//        System.out.println(sum);

//        Predicate<Integer> isEven = x -> x % 2 == 0;
//        System.out.println(isEven.test(1));

//        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
//        System.out.println(isEven.test(list.get(2)));
//
//        Predicate<Integer> isOdd = x -> x % 2 != 0;
//        System.out.println(isOdd.test(1));
//
//        Predicate<Integer> isEvenOdd = x -> x % 2 == 0;
//        System.out.println(isEvenOdd.test(1));

//        Predicate<String> startsWithLetterD = x -> x.toLowerCase().charAt(0) == 'd';
//        System.out.println(startsWithLetterD.test("Dharmendra"));

//        Predicate<String> endsWithLetterL = x -> x.toLowerCase().charAt(x.length() - 1) == 'l';
//        System.out.println(endsWithLetterL.test("Lovely"));

//        Predicate<String> and = startsWithLetterD.and(endsWithLetterL);
//        System.out.println(and.test("Doll")); // true
//
//        Predicate<String> or = startsWithLetterD.or(endsWithLetterL);
//        System.out.println(or.test("Dolly")); // true
//
//        Predicate<String> negate1 = startsWithLetterD.negate();
//        System.out.println(negate1.test("Dolly")); // false
//
//        Predicate<String> negate2 = startsWithLetterD.negate();
//        System.out.println(negate2.test("Lovely")); // true

        Student student1 = new Student("Ram", 25);
        Student student2 = new Student("Charlie", 19);

        Predicate<Student> predicate = student -> student.getAge() == 25;
        System.out.println(predicate.test(student1)); // true
        System.out.println(predicate.test(student2)); // false

        // isEqual
        Predicate<String> predicate1 = Predicate.isEqual("Ram");
        System.out.println(predicate1.test("Ram")); // true
        System.out.println(predicate1.test("Charlie")); // false

    }

    private static class Student {
        private String name;
        private Integer age;

        public Student(String name, Integer age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getAge() {
            return age;
        }

        public void setAge(Integer age) {
            this.age = age;
        }
    }
}
