package com.vector.example.constructorofvector;

import java.util.LinkedList;
import java.util.Vector;

public class ConstructorOfVector {
    static void main(String[] args) {

        // Initial Capacity modified
        Vector vector1 = new Vector(5);
        vector1.add(10);
        vector1.add(11);
        vector1.add(12);
        vector1.add(13);
        vector1.add(14);

        System.out.println("Initial Capacity of Vector : " + vector1.capacity()); // 5
        System.out.println(vector1);

        vector1.add(21);
        System.out.println("After adding Capacity of Vector : " + vector1.capacity()); // 5 * 2 = 10
        System.out.println(vector1);

        // InitialCapacity, capacityIncrement
        Vector vector2 = new Vector(5, 2);
        vector2.add(1);
        vector2.add(2);
        vector2.add(3);
        vector2.add(4);
        vector2.add(5);
        System.out.println("\nInitial Capacity of Vector : " + vector2.capacity());
        System.out.println(vector2);

        vector2.add(22);
        System.out.println("After adding Capacity of Vector : " + vector2.capacity()); // 5 + 2 = 7
        System.out.println(vector2);

        // Collection<? extends E>
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(33);
        linkedList.add(44);
        linkedList.add(55);
        linkedList.add(66);
        linkedList.add(77);

        Vector<Integer> vector3 = new Vector<>(linkedList);
        System.out.println(vector3);
    }
}
