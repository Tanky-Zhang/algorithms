package com.tanky.hot100.linkedlist;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PalindromeLinkedListTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{7}, true),
                Arguments.of(new int[]{0, 0}, true),
                Arguments.of(new int[]{1, 2}, false),
                Arguments.of(new int[]{1, 2, 2, 1}, true),
                Arguments.of(new int[]{1, 2, 3, 1}, false),
                Arguments.of(new int[]{1, 2, 9, 2, 1}, true),
                Arguments.of(new int[]{1, 2, 9, 3, 1}, false),
                Arguments.of(new int[]{1, 2, 3, 4}, false),
                Arguments.of(new int[100_000], true)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void detectsPalindrome(int[] values, boolean expected) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
        }
        assertEquals(expected, new PalindromeLinkedList().isPalindrome(head));
    }
}
