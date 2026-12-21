package com.tanky.hot100.linkedlist;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class SortListTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{}, new int[]{}),
                Arguments.of(new int[]{7}, new int[]{7}),
                Arguments.of(new int[]{2, 1}, new int[]{1, 2}),
                Arguments.of(new int[]{4, 2, 1, 3}, new int[]{1, 2, 3, 4}),
                Arguments.of(new int[]{-1, 5, 3, 4, 0}, new int[]{-1, 0, 3, 4, 5}),
                Arguments.of(new int[]{2, 1, 2, 1}, new int[]{1, 1, 2, 2}),
                Arguments.of(new int[]{1, 2, 3}, new int[]{1, 2, 3}));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void sortsAscending(int[] input, int[] expected) {
        ListNode head = null;
        for (int i = input.length - 1; i >= 0; i--) {
            head = new ListNode(input[i], head);
        }
        ListNode current = new SortList().sortList(head);
        for (int value : expected) {
            assertNotNull(current, "排序结果缺少节点");
            assertEquals(value, current.val);
            current = current.next;
        }
        assertNull(current, "排序结果包含多余节点或环");
    }
}
