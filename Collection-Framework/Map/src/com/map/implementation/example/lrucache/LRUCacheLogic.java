package com.map.implementation.example.lrucache;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheLogic<K, V> extends LinkedHashMap<K, V> {

    private int capacity;

    public LRUCacheLogic(int capacity) {
        super(capacity,  0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}
