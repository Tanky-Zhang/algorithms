package com.tanky.hot100.linkedlist;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class IntersectionOfTwoLinkedListsTest {
    static Stream<Arguments> cases() {
        ListNode shared = prepend(new int[]{8, 4, 5}, null);
        ListNode headShared = prepend(new int[]{2, 4}, null);
        ListNode tail = new ListNode(7);
        return Stream.of(
                Arguments.of(prepend(new int[]{4, 1}, shared), prepend(new int[]{5, 6, 1}, shared), shared),
                Arguments.of(headShared, headShared, headShared),
                Arguments.of(headShared, prepend(new int[]{1, 9, 1}, headShared), headShared),
                Arguments.of(prepend(new int[]{1, 2, 3}, tail), new ListNode(4, tail), tail),
                Arguments.of(prepend(new int[]{1, 2, 3}, null), prepend(new int[]{1, 2, 3}, null), null),
                Arguments.of(new ListNode(1), new ListNode(1), null),
                Arguments.of(prepend(new int[]{2, 6, 4}, null), prepend(new int[]{1, 5}, null), null)
        );
    }

    private static ListNode prepend(int[] values, ListNode suffix) {
        ListNode head = suffix;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
        }
        return head;
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsIdenticalNodeAndPreservesInput(ListNode headA, ListNode headB, ListNode expected) {
        verify(headA, headB, expected, false);
    }

    @ParameterizedTest
    @MethodSource("cases")
    void alignedReturnsIdenticalNodeAndPreservesInput(ListNode headA, ListNode headB, ListNode expected) {
        verify(headA, headB, expected, true);
    }

    private void verify(ListNode headA, ListNode headB, ListNode expected, boolean aligned) {
        Map<ListNode, ListNode> originalNext = new IdentityHashMap<>();
        Map<ListNode, Integer> originalValues = new IdentityHashMap<>();
        for (ListNode head : new ListNode[]{headA, headB}) {
            for (ListNode node = head; node != null && !originalNext.containsKey(node); node = node.next) {
                originalNext.put(node, node.next);
                originalValues.put(node, node.val);
            }
        }
        IntersectionOfTwoLinkedLists solution = new IntersectionOfTwoLinkedLists();
        ListNode result = aligned
                ? solution.getIntersectionNodeAligned(headA, headB)
                : solution.getIntersectionNode(headA, headB);
        assertSame(expected, result, "必须返回同一个节点对象，不能只比较值或新建节点");
        for (ListNode node : originalNext.keySet()) {
            assertSame(originalNext.get(node), node.next, "不能改变原链表连接");
            assertEquals(originalValues.get(node).intValue(), node.val, "不能改变节点值");
        }
    }
}
