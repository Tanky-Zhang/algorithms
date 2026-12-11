package com.tanky.hot100.linkedlist;

import java.util.HashSet;
import java.util.Set;

public class IntersectionOfTwoLinkedLists {
    public ListNode getIntersectionNodeAligned(ListNode headA, ListNode headB) {
        int lengthA = length(headA);
        int lengthB = length(headB);
        ListNode nodeA = headA;
        ListNode nodeB = headB;

        // 长链表先走长度差，使两个指针到尾部的距离相同。
        if (lengthA > lengthB) {
            nodeA = advance(nodeA, lengthA - lengthB);
        } else if (lengthB > lengthA) {
            nodeB = advance(nodeB, lengthB - lengthA);
        }

        // 对齐后统一扫描，相交时停在同一节点，否则同时到达 null。
        while (nodeA != nodeB) {
            nodeA = nodeA.next;
            nodeB = nodeB.next;
        }
        return nodeA;
    }

    private int length(ListNode head) {
        int count = 0;
        for (ListNode node = head; node != null; node = node.next) {
            count++;
        }
        return count;
    }

    private ListNode advance(ListNode node, int steps) {
        while (steps > 0) {
            node = node.next;
            steps--;
        }
        return node;
    }

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        Set<ListNode> nodesInA = new HashSet<>();
        for (ListNode node = headA; node != null; node = node.next) {
            nodesInA.add(node);
        }

        for (ListNode node = headB; node != null; node = node.next) {
            if (nodesInA.contains(node)) {
                return node;
            }
        }
        return null;
    }
}
