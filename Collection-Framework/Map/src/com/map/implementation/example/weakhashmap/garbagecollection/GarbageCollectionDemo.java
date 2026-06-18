package com.map.implementation.example.weakhashmap.garbagecollection;

public class GarbageCollectionDemo {

    static void main(String[] args) {
        Phone phone = new Phone("Apple", "16 pro max", "Golden");
        System.out.println(phone);

        phone = null;
//        System.gc();
        System.out.println(phone);
    }
}
