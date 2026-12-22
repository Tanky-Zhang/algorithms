package com.tanky.hot100.linkedlist;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    private static class ListNode {
        final int key;
        int value;
        ListNode prev;
        ListNode next;

        ListNode(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final ListNode head = new ListNode(0, 0);
    private final ListNode tail = new ListNode(0, 0);
    private final Map<Integer, ListNode> cache = new HashMap<>();

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        ListNode node = cache.get(key);
        if (node == null) {
            return -1;
        }
        moveToHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        ListNode node = cache.get(key);
        if (node != null) {
            node.value = value;
            moveToHead(node);
            return;
        }

        node = new ListNode(key, value);
        cache.put(key, node);
        addFirst(node);
        if (cache.size() > capacity) {
            ListNode oldest = tail.prev;
            remove(oldest);
            cache.remove(oldest.key);
        }
    }

    private void moveToHead(ListNode node) {
        remove(node);
        addFirst(node);
    }

    private void remove(ListNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addFirst(ListNode node) {
        ListNode first = head.next;
        node.prev = head;
        node.next = first;
        first.prev = node;
        head.next = node;
    }
}
