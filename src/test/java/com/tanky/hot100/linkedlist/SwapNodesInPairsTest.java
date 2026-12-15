package com.tanky.hot100.linkedlist;

import java.util.IdentityHashMap;
import java.util.Set;
import java.util.Collections;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;

class SwapNodesInPairsTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{}, new int[]{}),
                Arguments.of(new int[]{1}, new int[]{1}),
                Arguments.of(new int[]{1, 2}, new int[]{2, 1}),
                Arguments.of(new int[]{1, 2, 3}, new int[]{2, 1, 3}),
                Arguments.of(new int[]{1, 2, 3, 4}, new int[]{2, 1, 4, 3}),
                Arguments.of(new int[]{-2, 0, 5, 5, 9}, new int[]{0, -2, 5, 5, 9}),
                Arguments.of(new int[]{7, 7, 7, 7, 7, 7}, new int[]{7, 7, 7, 7, 7, 7}),
                Arguments.of(new int[]{100, 200, 300, 400, 500, 600}, new int[]{200, 100, 400, 300, 600, 500})
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void swapsAdjacentNodesWithoutCreatingNewNodes(int[] values, int[] expected) {
        Set<ListNode> originals = Collections.newSetFromMap(new IdentityHashMap<>());
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
            originals.add(head);
        }
        ListNode current = new SwapNodesInPairs().swapPairs(head);
        for (int value : expected) {
            assertNotNull(current);
            assertTrue(originals.remove(current));
            assertEquals(value, current.val);
            current = current.next;
        }
        assertNull(current);
        assertTrue(originals.isEmpty());
    }
}
