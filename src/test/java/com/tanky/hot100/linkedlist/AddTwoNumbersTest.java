package com.tanky.hot100.linkedlist;

import java.util.Arrays;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class AddTwoNumbersTest {
    static Stream<Arguments> cases() {
        int[] maxLengthNines = new int[100];
        Arrays.fill(maxLengthNines, 9);
        int[] maxLengthWithCarry = new int[101];
        maxLengthWithCarry[100] = 1;

        return Stream.of(
                Arguments.of(new int[]{2, 4, 3}, new int[]{5, 6, 4}, new int[]{7, 0, 8}),
                Arguments.of(new int[]{0}, new int[]{0}, new int[]{0}),
                Arguments.of(new int[]{0}, new int[]{0, 1}, new int[]{0, 1}),
                Arguments.of(new int[]{5}, new int[]{5}, new int[]{0, 1}),
                Arguments.of(new int[]{9, 9, 9}, new int[]{1}, new int[]{0, 0, 0, 1}),
                Arguments.of(new int[]{1}, new int[]{9, 9, 9}, new int[]{0, 0, 0, 1}),
                Arguments.of(new int[]{9}, new int[]{2, 3}, new int[]{1, 4}),
                Arguments.of(new int[]{1, 8}, new int[]{0}, new int[]{1, 8}),
                Arguments.of(maxLengthNines, new int[]{1}, maxLengthWithCarry)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsSumInReverseDigitOrder(int[] first, int[] second, int[] expected) {
        ListNode result = new AddTwoNumbers().addTwoNumbers(buildList(first), buildList(second));
        for (int digit : expected) {
            assertNotNull(result, "结果缺少数字");
            assertEquals(digit, result.val);
            result = result.next;
        }
        assertNull(result, "结果包含多余节点或形成环");
    }

    private ListNode buildList(int[] digits) {
        ListNode head = null;
        for (int i = digits.length - 1; i >= 0; i--) {
            head = new ListNode(digits[i], head);
        }
        return head;
    }
}
