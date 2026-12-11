package com.tanky.hot100.matrix;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class RotateImageTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                        new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}),
                Arguments.of(new int[][]{{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}},
                        new int[][]{{15, 13, 2, 5}, {14, 3, 4, 1}, {12, 6, 8, 9}, {16, 7, 10, 11}}),
                Arguments.of(new int[][]{{1}}, new int[][]{{1}}),
                Arguments.of(new int[][]{{1, 2}, {3, 4}}, new int[][]{{3, 1}, {4, 2}}),
                Arguments.of(new int[][]{{-1, 0}, {2, -3}}, new int[][]{{2, -1}, {-3, 0}}),
                Arguments.of(new int[][]{{0, 0}, {0, 0}}, new int[][]{{0, 0}, {0, 0}}),
                Arguments.of(new int[][]{{1, 1, 2}, {1, 0, 2}, {3, 3, 3}},
                        new int[][]{{3, 1, 1}, {3, 0, 1}, {3, 2, 2}})
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void rotatesClockwiseAndWritesBackIntoInput(int[][] input, int[][] expected) {
        int[][] matrix = Arrays.stream(input).map(int[]::clone).toArray(int[][]::new);
        new RotateImage().rotate(matrix);
        assertEquals(expected.length, matrix.length);
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], matrix[i]);
        }
    }
}
