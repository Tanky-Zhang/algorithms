package com.tanky.hot100.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MergeIntervalsTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}},
                        new int[][]{{1, 6}, {8, 10}, {15, 18}}),
                Arguments.of(new int[][]{{1, 4}, {4, 5}}, new int[][]{{1, 5}}),
                Arguments.of(new int[][]{{4, 7}, {1, 4}}, new int[][]{{1, 7}}),
                Arguments.of(new int[][]{{1, 4}}, new int[][]{{1, 4}}),
                Arguments.of(new int[][]{{1, 10}, {2, 3}, {4, 8}}, new int[][]{{1, 10}}),
                Arguments.of(new int[][]{{1, 4}, {1, 2}, {1, 4}}, new int[][]{{1, 4}}),
                Arguments.of(new int[][]{{5, 6}, {1, 2}, {3, 4}}, new int[][]{{1, 2}, {3, 4}, {5, 6}}),
                Arguments.of(new int[][]{{1, 2}, {2, 3}, {3, 4}}, new int[][]{{1, 4}}),
                Arguments.of(new int[][]{{0, 0}, {0, 1}, {2, 2}}, new int[][]{{0, 1}, {2, 2}}),
                Arguments.of(new int[][]{{0, 10_000}, {5, 5}}, new int[][]{{0, 10_000}})
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void mergesAllOverlappingClosedIntervals(int[][] intervals, int[][] expected) {
        int[][] input = Arrays.stream(intervals).map(int[]::clone).toArray(int[][]::new);
        int[][] result = new MergeIntervals().merge(input);
        assertNotNull(result);
        for (int[] interval : result) {
            assertNotNull(interval);
            assertEquals(2, interval.length);
            assertTrue(interval[0] <= interval[1]);
        }
        int[][] normalized = Arrays.stream(result).map(int[]::clone).toArray(int[][]::new);
        Arrays.sort(normalized, Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));
        assertEquals(expected.length, normalized.length);
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], normalized[i]);
        }
    }
}
