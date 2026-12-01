package com.tanky.hot100.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MaximumSubarrayTest {
    static Stream<Arguments> cases() {
        int[] positive = new int[100_000];
        Arrays.fill(positive, 10_000);
        return Stream.of(
                Arguments.of(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}, 6),
                Arguments.of(new int[]{1}, 1),
                Arguments.of(new int[]{5, 4, -1, 7, 8}, 23),
                Arguments.of(new int[]{-5}, -5),
                Arguments.of(new int[]{-3, -1, -2}, -1),
                Arguments.of(new int[]{0, 0}, 0),
                Arguments.of(new int[]{-2, 0, -1}, 0),
                Arguments.of(new int[]{2, -1, 2}, 3),
                Arguments.of(new int[]{-5, 2, 3}, 5),
                Arguments.of(new int[]{2, 3, -9}, 5),
                Arguments.of(new int[]{1, -2, 3, 4, -1}, 7),
                Arguments.of(positive, 1_000_000_000)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsMaximumSumOfANonemptyContinuousSubarray(int[] nums, int expected) {
        assertEquals(expected, new MaximumSubarray().maxSubArray(nums.clone()));
    }
}
