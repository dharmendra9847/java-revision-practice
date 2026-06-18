package com.arraylistdemo.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayListDemo {
    static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(7);
        list.add(3);
        list.add(8);
        list.add(4);
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(6);

        // UNORDER LIST
        System.out.println("\n=== SORTS IN UNORDER LIST ===");
        System.out.println(list);

        // CONVERTING TO ARRAY
        Object[] array = list.toArray();
        //System.out.println(Arrays.toString(array));

        Integer[] array1 = list.toArray(new Integer[0]);
        //System.out.println(Arrays.toString(array1));

        // SORTING AN ARRAYLIST
        System.out.println("\n=== NATURAL SORTING ORDER LIST ===");
        //Collections.sort(list); // Sorts in natural order
        list.sort(null);
        System.out.println(list);
    }
}
