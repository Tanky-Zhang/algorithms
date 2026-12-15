package com.tanky.hot100.linkedlist;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;

class RemoveNthNodeFromEndOfListTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 4, 5}, 2),
                Arguments.of(new int[]{1}, 1),
                Arguments.of(new int[]{1, 2}, 1),
                Arguments.of(new int[]{1, 2}, 2),
                Arguments.of(new int[]{1, 2, 3}, 3),
                Arguments.of(new int[]{1, 2, 3}, 1),
                Arguments.of(new int[]{7, 7, 7, 7}, 2),
                Arguments.of(new int[]{0, 1, 0, 2, 0}, 3));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void removesExactlyTheNthNodeFromEnd(int[] values, int n) {
        assertRemoval(values, n, false);
    }

    @ParameterizedTest
    @MethodSource("cases")
    void onePassRemovesExactlyTheNthNodeFromEnd(int[] values, int n) {
        assertRemoval(values, n, true);
    }

    private void assertRemoval(int[] values, int n, boolean onePass) {
        ListNode[] nodes = new ListNode[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new ListNode(values[i]);
            if (i > 0) nodes[i - 1].next = nodes[i];
        }
        RemoveNthNodeFromEndOfList solution = new RemoveNthNodeFromEndOfList();
        ListNode current = onePass
                ? solution.removeNthFromEndOnePass(nodes[0], n)
                : solution.removeNthFromEnd(nodes[0], n);
        int removedIndex = values.length - n;
        for (int i = 0; i < values.length; i++) {
            if (i == removedIndex) continue;
            assertSame(nodes[i], current, "应保留原节点及顺序，仅跳过待删除节点");
            assertEquals(values[i], current.val, "不应改写节点值");
            current = current.next;
        }
        assertNull(current, "结果尾部应为null，不得多出节点或成环");
    }
}
