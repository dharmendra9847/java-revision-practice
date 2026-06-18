package com.map.implementation.example.weakhashmap.weakhashmap;

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapDemo {

    static void main(String[] args) {

        WeakHashMap<String, Image> imageCache = new WeakHashMap<>();

        loadCache(imageCache);

//        imageCache.put(new  String("image1"), new Image("image1.jpg"));
//        imageCache.put(new  String("image2"), new Image("image2.jpg"));

        System.out.println(imageCache);

        System.gc();
        simulateApplicationRunning();
        System.out.println("Cache after running (some entries may be cleared) : " + imageCache);
    }

    public static void loadCache(Map<String, Image> imageCache) {

        String key1 = new  String("image1");
        String key2 = new  String("image2");

        imageCache.put(key1, new Image("image1.jpg"));
        imageCache.put(key2, new Image("image2.jpg"));
    }

    private static void simulateApplicationRunning() {

        try {
            System.out.println("simulating application running...");
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
