package com.tanky.hot100.matrix;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class SetMatrixZeroesTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}},
                        new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}),
                Arguments.of(new int[][]{{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}},
                        new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}),
                Arguments.of(new int[][]{{1, 2}, {3, 4}}, new int[][]{{1, 2}, {3, 4}}),
                Arguments.of(new int[][]{{0}}, new int[][]{{0}}),
                Arguments.of(new int[][]{{5}}, new int[][]{{5}}),
                Arguments.of(new int[][]{{1, 0, 3}}, new int[][]{{0, 0, 0}}),
                Arguments.of(new int[][]{{1}, {0}, {3}}, new int[][]{{0}, {0}, {0}}),
                Arguments.of(new int[][]{{1, 0, 3}, {4, 5, 6}}, new int[][]{{0, 0, 0}, {4, 0, 6}}),
                Arguments.of(new int[][]{{1, 2}, {0, 4}, {5, 6}}, new int[][]{{0, 2}, {0, 0}, {0, 6}}),
                Arguments.of(new int[][]{{1, 2, 3}, {4, 5, 0}}, new int[][]{{1, 2, 0}, {0, 0, 0}}),
                Arguments.of(new int[][]{{0, 0}, {0, 0}}, new int[][]{{0, 0}, {0, 0}}),
                Arguments.of(new int[][]{{Integer.MIN_VALUE, 1}, {2, Integer.MAX_VALUE}},
                        new int[][]{{Integer.MIN_VALUE, 1}, {2, Integer.MAX_VALUE}})
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void zeroesRowsAndColumnsUsingOriginalZeroPositions(int[][] input, int[][] expected) {
        int[][] matrix = Arrays.stream(input).map(int[]::clone).toArray(int[][]::new);
        new SetMatrixZeroes().setZeroes(matrix);
        assertEquals(expected.length, matrix.length);
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], matrix[i]);
        }
    }
}
