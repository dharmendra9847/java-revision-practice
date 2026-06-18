package com.vector.example;

import java.util.Vector;

public class VectorMain {
    public static void main(String[] args) {

        // Initial Capacity
        Vector<Integer> vector = new Vector<>();
        vector.add(1);
        vector.add(2);
        vector.add(3);
        vector.add(4);
        vector.add(5);
        vector.add(6);
        vector.add(7);
        vector.add(8);
        vector.add(9);
        vector.add(10);

        System.out.println("Initial Capacity of Vector : " + vector.capacity()); // 10

        vector.add(11);
        System.out.println("After add than Capacity of Vector : " + vector.capacity()); // 10 * 2 = 20

        System.out.println(vector);
    }
}
