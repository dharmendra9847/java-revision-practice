package com.map.implementation.example.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Random;

public class IteratorDemo {

    static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        Random random = new Random();

        // Add 10 random numbers between 1 and 100
        for (int i = 0; i < 10; i++) {
            list.add(random.nextInt(100) + 1);
        }

        System.out.println("Using Enhanced For Loop:");
        for (int i : list) {
            System.out.println(i);
        }

        System.out.println("\nUsing Iterator:");
        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }


        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

//        for (Integer number : numbers) {
//            if (number % 2 == 0) {
//                numbers.remove(number);
//                System.out.println(numbers);
//            }
//        }

        Iterator<Integer> iterator1 = numbers.iterator();
        while (iterator1.hasNext()) {
            if (iterator1.next() == 2) {
                iterator1.remove();
            }
        }
        System.out.println("\nAfter Removed Using Iterator: " + numbers);
        ListIterator<Integer> listIterator = numbers.listIterator();
        listIterator.hasPrevious();
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }
    }
}
