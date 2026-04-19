package com.vita;

public class Main {
    public static void main(String[] args) {

        LruCache<Integer, String> cache = new LruCache<>(3);

        // Test 1: Basic insertion
        cache.cacheInsert(1, "Dayo");
        cache.cacheInsert(2, "Tolu");
        cache.cacheInsert(3, "Sola");

        // Test 2: Basic retrieval
        System.out.println(cache.get(1)); // should print Dayo

        // Test 3: Eviction — cache is full, adding 4 should evict LRU
        // After get(1), order is: 1(Dayo) → 3(Sola) → 2(Tolu)
        // So Tolu should be evicted
        cache.cacheInsert(4, "Kemi");
        System.out.println(cache.get(2)); // should print -1 (evicted)
        System.out.println(cache.get(4)); // should print Kemi

        // Test 4: Update existing key
        cache.cacheInsert(3, "Sola Updated");
        System.out.println(cache.get(3)); // should print Sola Updated

        // Test 5: Get moves item to front
        // After test 4, order is: 3 → 4 → 1
        // Adding new item should evict 1 (Dayo)
        cache.cacheInsert(5, "Emeka");
        System.out.println(cache.get(1)); // should print -1 (evicted)

    }
}