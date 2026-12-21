package com.tanky.hot100.linkedlist;

import java.util.HashMap;
import java.util.Map;

public class CopyListWithRandomPointer {
    public RandomNode copyRandomList(RandomNode head) {
        Map<RandomNode, RandomNode> copies = new HashMap<>();
        for (RandomNode cur = head; cur != null; cur = cur.next) {
            RandomNode copy = getOrCreateCopy(cur, copies);
            copy.next = getOrCreateCopy(cur.next, copies);
            copy.random = getOrCreateCopy(cur.random, copies);
        }
        return copies.get(head);
    }

    private RandomNode getOrCreateCopy(RandomNode original, Map<RandomNode, RandomNode> copies) {
        if (original == null) {
            return null;
        }
        return copies.computeIfAbsent(original, node -> new RandomNode(node.val));
    }

    public static class RandomNode {
        public int val;
        public RandomNode next;
        public RandomNode random;

        public RandomNode(int val) {
            this.val = val;
        }
    }
}
