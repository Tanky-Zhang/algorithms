package com.tanky.hot100.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ProductOfArrayExceptSelfTest {
    static Stream<Arguments> cases() {
        int[] ones = new int[100_000];
        Arrays.fill(ones, 1);
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 4}, new int[]{24, 12, 8, 6}),
                Arguments.of(new int[]{-1, 1, 0, -3, 3}, new int[]{0, 0, 9, 0, 0}),
                Arguments.of(new int[]{2, 3}, new int[]{3, 2}),
                Arguments.of(new int[]{0, 2, 3}, new int[]{6, 0, 0}),
                Arguments.of(new int[]{2, 3, 0}, new int[]{0, 0, 6}),
                Arguments.of(new int[]{0, 2, 0}, new int[]{0, 0, 0}),
                Arguments.of(new int[]{-1, -2, -3, -4}, new int[]{-24, -12, -8, -6}),
                Arguments.of(new int[]{1, -2, 3, -4}, new int[]{24, -12, 8, -6}),
                Arguments.of(new int[]{30, 30, 30, 30, 30, 30}, new int[]{24_300_000, 24_300_000, 24_300_000, 24_300_000, 24_300_000, 24_300_000}),
                Arguments.of(ones, ones.clone())
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsProductOfEveryOtherPosition(int[] nums, int[] expected) {
        assertArrayEquals(expected, new ProductOfArrayExceptSelf().productExceptSelf(nums.clone()));
    }
}
