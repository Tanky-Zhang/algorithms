package com.tanky.hot100.matrix;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SearchA2DMatrixIITest {
    static Stream<Arguments> cases() {
        int[][] example = {
                {1, 4, 7, 11, 15}, {2, 5, 8, 12, 19}, {3, 6, 9, 16, 22},
                {10, 13, 14, 17, 24}, {18, 21, 23, 26, 30}
        };
        return Stream.of(
                Arguments.of(example, 5, true),
                Arguments.of(example, 20, false),
                Arguments.of(example, 1, true),
                Arguments.of(example, 30, true),
                Arguments.of(example, 0, false),
                Arguments.of(example, 31, false),
                Arguments.of(new int[][]{{1}}, 1, true),
                Arguments.of(new int[][]{{1}}, 2, false),
                Arguments.of(new int[][]{{-3, 0, 4, 8}}, 4, true),
                Arguments.of(new int[][]{{-3}, {0}, {4}, {8}}, 2, false),
                Arguments.of(new int[][]{{1, 4}, {2, 5}, {3, 6}}, 3, true),
                Arguments.of(new int[][]{{1, 1, 3}, {1, 2, 4}}, 2, true),
                Arguments.of(new int[][]{{-1_000_000_000, 0}, {-2, 1_000_000_000}},
                        1_000_000_000, true)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void findsTargetInRowAndColumnSortedMatrix(int[][] matrix, int target, boolean expected) {
        int[][] input = java.util.Arrays.stream(matrix).map(int[]::clone).toArray(int[][]::new);
        assertEquals(expected, new SearchA2DMatrixII().searchMatrix(input, target));
    }
}
