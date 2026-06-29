package com.java8.lambdaexpression.example.predicates;

import java.util.function.IntPredicate;

public class PredicatesMain {

    static void main(String[] args) {

        // Anonymous new IntPredicate() can be replaced with lambda
//        IntPredicate predicate = new IntPredicate() {
//            @Override
//            public boolean test(int x) {
//                return x % 2 == 0;
//            }
//        };
//        System.out.println(predicate.test(2));

        //Lambda
        IntPredicate predicate = x -> x % 2 == 0;
        //System.out.println(predicate.test(2));

        // Anonymous new IntPredicate() can be replaced with lambda
//        new IntPredicate() {
//            @Override
//            public boolean test(int x) {
//                return x % 2 == 0;
//            }
//        }.test(2);

        // Anonymous new IntPredicate()
//        new IntPredicate() {
//            @Override
//            public boolean test(int x) {
//                return x % 2 == 0;
//            }
//        }.test(2);

        //Lambda
//        ((IntPredicate) x -> x % 2 == 0).test(9);

        ((IntPredicate) x -> x % 2 == 0).test(9);
        //System.out.println(false);

//        IntPredicate lessThan18 = new IntPredicate() {
//            @Override
//            public boolean test(int age) {
//                if (age < 18) {
//                    return true;
//                } else  {
//                    return false;
//                }
//            }
//        };

//        IntPredicate lessThan18 = age -> {
//            if (age < 18) {
//                return true;
//            } else  {
//                return false;
//            }
//        };

        IntPredicate lessThan18 = age -> age < 18;
//        System.out.println("Less than 18: " + lessThan18.test(19));

        IntPredicate greaterThan18 = age -> age > 18;
//        System.out.println("Greater than 18: " + greaterThan18.test(19));
        //System.out.println((lessThan18).and(greaterThan18).test(19));
        System.out.println((lessThan18).and(greaterThan18).negate().test(19));
        System.out.println((lessThan18).or(greaterThan18).negate().test(19));
        System.out.println(lessThan18.or(greaterThan18).negate().test(9));
    }
}
