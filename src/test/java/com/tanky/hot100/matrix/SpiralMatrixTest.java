package com.tanky.hot100.matrix;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SpiralMatrixTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                        List.of(1, 2, 3, 6, 9, 8, 7, 4, 5)),
                Arguments.of(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}},
                        List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7)),
                Arguments.of(new int[][]{{5}}, List.of(5)),
                Arguments.of(new int[][]{{1, 2, 3, 4}}, List.of(1, 2, 3, 4)),
                Arguments.of(new int[][]{{1}, {2}, {3}, {4}}, List.of(1, 2, 3, 4)),
                Arguments.of(new int[][]{{1, 2}, {3, 4}}, List.of(1, 2, 4, 3)),
                Arguments.of(new int[][]{{1, 2, 3}, {4, 5, 6}}, List.of(1, 2, 3, 6, 5, 4)),
                Arguments.of(new int[][]{{1, 2}, {3, 4}, {5, 6}}, List.of(1, 2, 4, 6, 5, 3)),
                Arguments.of(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}},
                        List.of(1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5, 6, 7, 11, 10)),
                Arguments.of(new int[][]{{-1, 0}, {0, -1}}, List.of(-1, 0, -1, 0))
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsEveryElementOnceInClockwiseSpiralOrder(int[][] matrix, List<Integer> expected) {
        int[][] input = Arrays.stream(matrix).map(int[]::clone).toArray(int[][]::new);
        assertEquals(expected, new SpiralMatrix().spiralOrder(input));
    }
}
