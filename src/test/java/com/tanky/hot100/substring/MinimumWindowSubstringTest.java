package com.tanky.hot100.substring;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MinimumWindowSubstringTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of("ADOBECODEBANC", "ABC", "BANC"),
                Arguments.of("a", "a", "a"),
                Arguments.of("a", "aa", ""),
                Arguments.of("abc", "d", ""),
                Arguments.of("a", "A", ""),
                Arguments.of("aAb", "Ab", "Ab"),
                Arguments.of("AAABBC", "AABC", "AABBC"),
                Arguments.of("ZZABC", "ABC", "ABC"),
                Arguments.of("ABCZZ", "ABC", "ABC"),
                Arguments.of("abc", "cba", "abc"),
                Arguments.of("bba", "ab", "ba"),
                Arguments.of("a".repeat(99_999) + "B", "aB", "aB")
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsShortestCoverIncludingCharacterMultiplicities(String s, String t, String expected) {
        assertEquals(expected, new MinimumWindowSubstring().minWindow(s, t));
    }
}
