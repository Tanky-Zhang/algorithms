package com.tanky.hot100.linkedlist;

public class CopyListWithRandomPointer {
    public RandomNode copyRandomList(RandomNode head) {
        throw new UnsupportedOperationException("待独立实现：138. 随机链表的复制");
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
