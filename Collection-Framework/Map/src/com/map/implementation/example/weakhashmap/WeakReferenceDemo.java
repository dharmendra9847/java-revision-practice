package com.map.implementation.example.weakhashmap;

import java.lang.ref.WeakReference;

public class WeakReferenceDemo {

    static void main(String[] args) {

        WeakReference<SmartPhone> phoneWeakReference = new WeakReference(new SmartPhone("Apple", "16 pro max", "Silver Grey"));
        System.out.println(phoneWeakReference.get());
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(phoneWeakReference.get());
    }
}
