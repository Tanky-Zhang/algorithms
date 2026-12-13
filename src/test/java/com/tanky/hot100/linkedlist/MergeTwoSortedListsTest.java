package com.tanky.hot100.linkedlist;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MergeTwoSortedListsTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 4}, new int[]{1, 3, 4}, new int[]{1, 1, 2, 3, 4, 4}),
                Arguments.of(new int[]{}, new int[]{}, new int[]{}),
                Arguments.of(new int[]{}, new int[]{0}, new int[]{0}),
                Arguments.of(new int[]{-2, 0}, new int[]{}, new int[]{-2, 0}),
                Arguments.of(new int[]{-3, -1}, new int[]{0, 3, 5}, new int[]{-3, -1, 0, 3, 5}),
                Arguments.of(new int[]{2, 3, 4}, new int[]{1}, new int[]{1, 2, 3, 4}),
                Arguments.of(new int[]{2, 2}, new int[]{2, 2, 2}, new int[]{2, 2, 2, 2, 2}),
                Arguments.of(new int[]{-5, 0, 6}, new int[]{-3, 1, 9}, new int[]{-5, -3, 0, 1, 6, 9})
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void mergesOriginalNodesInNondecreasingOrder(int[] first, int[] second, int[] expected) {
        Set<ListNode> originalNodes = Collections.newSetFromMap(new IdentityHashMap<>());
        ListNode list1 = buildList(first, originalNodes);
        ListNode list2 = buildList(second, originalNodes);
        ListNode current = new MergeTwoSortedLists().mergeTwoLists(list1, list2);

        for (int value : expected) {
            assertNotNull(current, "合并结果缺少节点");
            assertTrue(originalNodes.remove(current), "结果应仅包含原节点，每个节点出现一次");
            assertEquals(value, current.val);
            current = current.next;
        }
        assertNull(current, "链表末尾应为 null");
        assertTrue(originalNodes.isEmpty(), "应保留全部原节点");
    }

    private ListNode buildList(int[] values, Set<ListNode> originalNodes) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
            originalNodes.add(head);
        }
        return head;
    }
}
