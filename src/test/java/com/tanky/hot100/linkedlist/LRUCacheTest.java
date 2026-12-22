package com.tanky.hot100.linkedlist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LRUCacheTest {
    @Test
    void readingAnEntryProtectsItFromTheNextEviction() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        assertEquals(10, cache.get(1));
        cache.put(3, 30);
        assertEquals(-1, cache.get(2));
        assertEquals(10, cache.get(1));
        assertEquals(30, cache.get(3));
    }

    @Test
    void updatingAnEntryRefreshesItsRecencyWithoutGrowingTheCache() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(1, 11);
        assertEquals(20, cache.get(2));
        cache.put(1, 12);
        cache.put(3, 30);
        assertEquals(-1, cache.get(2));
        assertEquals(12, cache.get(1));
    }

    @Test
    void capacityOneKeepsOnlyTheLastInsertedKey() {
        LRUCache cache = new LRUCache(1);
        assertEquals(-1, cache.get(1));
        cache.put(1, 0);
        assertEquals(0, cache.get(1));
        cache.put(2, 20);
        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
    }
}
