package com.arraylistdemo;

import java.lang.reflect.Field;
import java.util.ArrayList;

public class ArrayListReflectionDemo {

    static void main(String[] args) {

        ArrayList<Integer> arrayList = new ArrayList<>(10);
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(6);
        arrayList.add(7);
        arrayList.add(8);
        arrayList.add(9);
        arrayList.add(10);

        System.out.println("ArrayList Size : " + arrayList.size());

        for (int i = 0; i < arrayList.size(); i++) {
            System.out.print("ArrayList All Elements : " + arrayList.get(i));
        }

        Field field;
        try {
            field = ArrayList.class.getDeclaredField("elementData");
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
        field.setAccessible(true);
        Object[] elementData;
        try {
            elementData = (Object[]) field.get(arrayList);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        System.out.println("\n=== ARRAYLIST DEFAULT CAPACITY ===");
        System.out.println("ArrayList Capacity : " + elementData.length);

        arrayList.add(20);

        try {
            elementData = (Object[]) field.get(arrayList);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        System.out.println("\n=== AFTER ADDED ONE ELEMENT  ARRAYLIST CURRENT CAPACITY ===");
        System.out.println("ArrayList Capacity : " + elementData.length);

        arrayList.remove(2);
        arrayList.remove(2);
        arrayList.remove(2);
        arrayList.remove(2);
        arrayList.remove(2);
        arrayList.remove(2);
        arrayList.remove(2);


        try {
            elementData = (Object[]) field.get(arrayList);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        // ARRAYLIST NOT SHRINK SIZE AUTOMATICALLY
        System.out.println("\n=== AFTER REMOVED ARRAYLIST CURRENT CAPACITY ===");
        System.out.println("ArrayList Capacity : " + elementData.length);

        // TO DO THE SHRINK SIZE ARRAYLIST DO MANUALLY
        arrayList.trimToSize();

        try {
            elementData = (Object[]) field.get(arrayList);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        System.out.println("\n=== AFTER REMOVED ARRAYLIST CURRENT CAPACITY ===");
        System.out.println("ArrayList Capacity : " + elementData.length);
    }
}
