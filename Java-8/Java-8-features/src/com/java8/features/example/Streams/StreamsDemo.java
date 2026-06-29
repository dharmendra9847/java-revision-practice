package com.java8.features.example.Streams;

import java.util.Arrays;

public class StreamsDemo {

    public static void main(String[] args) {

        // Imperative approach
        int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println(sum);

        // Declarative approach (stream)
        int[] arr2 = {1, 2, 3, 4, 5, 6};
        int sum2 = Arrays.stream(arr2).sum();
        System.out.println(sum2);

        int[] arr3 = {1, 2, 3, 4, 5};
        int sumOfEvenNumbers = Arrays.stream(arr3).filter(n -> n % 2 == 0).sum();
        System.out.println("Sum Of Even Numbers is: " + sumOfEvenNumbers);
    }
}
