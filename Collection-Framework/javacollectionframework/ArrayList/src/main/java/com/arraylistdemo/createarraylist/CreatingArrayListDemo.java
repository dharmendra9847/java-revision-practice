package com.arraylistdemo.createarraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CreatingArrayListDemo {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("Alice");
        System.out.println(list.getClass().getName());

        List<String> list1 = Arrays.asList("Monday", "Tuesday");
        System.out.println(list1.getClass().getName());
        //list1.add("Wednesday"); // Exception in thread "main" java.lang.UnsupportedOperationException
        list1.set(1, "Wednesday");
        System.out.println(list1);

        String[] array = {"Apple", "Banana", "Pear", "Cherry"};
        List<String> list2 = Arrays.asList(array);
        System.out.println(list2.getClass().getName());
        //list2.add("Mango"); // Exception in thread "main" java.lang.UnsupportedOperationException
        list2.set(2, "Mango");
        System.out.println(list2);

        List<Integer> list3 = List.of(1, 2, 3, 4, 5);
        System.out.println(list3.getClass().getName());
        // list3.set(3, 4); // Immutable object is modified
        // list3.add(6);
        System.out.println(list3);

        ArrayList<String> list4 = new ArrayList<>(list2);
        list4.add("Mango");
        System.out.println(list4.getClass().getName());
        System.out.println(list4);
    }
}
