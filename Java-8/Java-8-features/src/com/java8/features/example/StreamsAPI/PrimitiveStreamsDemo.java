package com.java8.features.example.StreamsAPI;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class PrimitiveStreamsDemo {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5};
        IntStream stream = Arrays.stream(array);
        System.out.println(IntStream.range(1, 6).boxed().collect(Collectors.toList()));
        System.out.println(IntStream.rangeClosed(1, 6).boxed().collect(Collectors.toList()));

        IntStream.of(1, 2, 3, 4, 5).forEach(System.out::println);

        IntStream ints = new Random().ints(5);
        System.out.println(ints.boxed().toList());

        DoubleStream doubles = new Random().doubles(5);
        //System.out.println(doubles.boxed().toList());
//        System.out.println(doubles.sum());
//        System.out.println(doubles.summaryStatistics());
        System.out.println(doubles.mapToInt(x-> (int) (x + 1)));

    }
}
