package com.tanky.hot100.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

class RotateArrayTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 4, 5, 6, 7}, 3, new int[]{5, 6, 7, 1, 2, 3, 4}),
                Arguments.of(new int[]{-1, -100, 3, 99}, 2, new int[]{3, 99, -1, -100}),
                Arguments.of(new int[]{1, 2, 3}, 0, new int[]{1, 2, 3}),
                Arguments.of(new int[]{1}, 100_000, new int[]{1}),
                Arguments.of(new int[]{1, 2, 3}, 3, new int[]{1, 2, 3}),
                Arguments.of(new int[]{1, 2, 3}, 4, new int[]{3, 1, 2}),
                Arguments.of(new int[]{1, 2, 3, 4}, 6, new int[]{3, 4, 1, 2}),
                Arguments.of(new int[]{1, 2, 3, 4}, 1, new int[]{4, 1, 2, 3}),
                Arguments.of(new int[]{1, 2, 3, 4}, 3, new int[]{2, 3, 4, 1}),
                Arguments.of(new int[]{0, 0, 1, 0}, 2, new int[]{1, 0, 0, 0}),
                Arguments.of(new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, 1,
                        new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0})
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void rotatesRightAndWritesBackIntoOriginalArray(int[] input, int k, int[] expected) {
        int[] nums = input.clone();
        new RotateArray().rotate(nums, k);
        assertArrayEquals(expected, nums);
    }

    @ParameterizedTest
    @MethodSource("cases")
    void rotatesInPlaceWithBoundedExecution(int[] input, int k, int[] expected) {
        int[] nums = input.clone();
        assertTimeoutPreemptively(Duration.ofSeconds(1),
                () -> new RotateArray().rotateInPlace(nums, k),
                "反转循环必须推进左右指针并结束");
        assertArrayEquals(expected, nums);
    }
}
