package com.tanky.hot100.linkedlist;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ReverseLinkedListTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of((Object) new int[]{1, 2, 3, 4, 5}),
                Arguments.of((Object) new int[]{1, 2}),
                Arguments.of((Object) new int[]{}),
                Arguments.of((Object) new int[]{7}),
                Arguments.of((Object) new int[]{2, 2, 2}),
                Arguments.of((Object) new int[]{-5000, 0, 5000})
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void reversesOriginalNodesWithoutCyclesOrValueChanges(int[] values) {
        ListNode[] nodes = new ListNode[values.length];
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            nodes[i] = new ListNode(values[i], head);
            head = nodes[i];
        }
        ListNode current = new ReverseLinkedList().reverseList(head);
        for (int i = nodes.length - 1; i >= 0; i--) {
            assertSame(nodes[i], current, "应复用原节点并反转连接，不能只交换值");
            assertEquals(values[i], current.val);
            current = current.next;
        }
        assertNull(current, "原头节点应成为尾节点且 next 为 null，不能成环");
    }
}
