package com.tanky.hot100.linkedlist;

import java.time.Duration;
import java.util.function.Predicate;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

class LinkedListCycleTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{}, -1),
                Arguments.of(new int[]{1}, -1),
                Arguments.of(new int[]{1}, 0),
                Arguments.of(new int[]{1, 2}, -1),
                Arguments.of(new int[]{1, 2}, 0),
                Arguments.of(new int[]{3, 2, 0, -4}, 1),
                Arguments.of(new int[]{1, 2, 3}, 2),
                Arguments.of(new int[]{7, 7, 7}, -1)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void detectsCycle(int[] values, int pos) {
        assertCycle(values, pos, new LinkedListCycle()::hasCycle);
    }

    @ParameterizedTest
    @MethodSource("cases")
    void detectsCycleWithTwoPointers(int[] values, int pos) {
        assertCycle(values, pos, new LinkedListCycle()::hasCycleTwoPointers);
    }

    private void assertCycle(int[] values, int pos, Predicate<ListNode> hasCycle) {
        ListNode[] nodes = new ListNode[values.length];
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
            nodes[i] = head;
        }
        if (pos >= 0) {
            nodes[nodes.length - 1].next = nodes[pos];
        }

        ListNode input = head;
        assertTimeoutPreemptively(Duration.ofSeconds(1),
                () -> assertEquals(pos >= 0, hasCycle.test(input)));
    }
}
