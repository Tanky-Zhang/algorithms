package com.tanky.hot100.linkedlist;

import java.time.Duration;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

class LinkedListCycleIITest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{}, -1),
                Arguments.of(new int[]{1}, -1),
                Arguments.of(new int[]{1}, 0),
                Arguments.of(new int[]{1, 2}, 0),
                Arguments.of(new int[]{3, 2, 0, -4}, 1),
                Arguments.of(new int[]{7, 7, 7}, 1),
                Arguments.of(new int[]{7, 7, 7}, -1),
                Arguments.of(new int[]{1, 2, 3, 4}, 3),
                Arguments.of(new int[]{1, 2, 3, 4, 5, 6, 7}, 5)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsOriginalEntryAndPreservesList(int[] values, int pos) {
        ListNode[] nodes = new ListNode[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new ListNode(values[i]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }
        ListNode head = nodes.length == 0 ? null : nodes[0];
        ListNode entry = pos < 0 ? null : nodes[pos];
        if (nodes.length > 0) {
            nodes[nodes.length - 1].next = entry;
        }

        ListNode actual = assertTimeoutPreemptively(Duration.ofSeconds(1),
                () -> new LinkedListCycleII().detectCycle(head));
        assertSame(entry, actual);
        for (int i = 0; i < nodes.length; i++) {
            assertEquals(values[i], nodes[i].val);
            ListNode expectedNext = i + 1 < nodes.length ? nodes[i + 1] : entry;
            assertSame(expectedNext, nodes[i].next);
        }
    }
}
