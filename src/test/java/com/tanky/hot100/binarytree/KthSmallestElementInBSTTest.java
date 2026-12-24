package com.tanky.hot100.binarytree;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KthSmallestElementInBSTTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new TreeNode(0), 1, 0),
                Arguments.of(sampleTree(), 1, 2),
                Arguments.of(sampleTree(), 3, 6),
                Arguments.of(sampleTree(), 4, 8),
                Arguments.of(sampleTree(), 6, 14),
                Arguments.of(new TreeNode(9, new TreeNode(5, new TreeNode(1), null), null), 2, 5),
                Arguments.of(new TreeNode(2, null, new TreeNode(7, null, new TreeNode(9))), 3, 9)
        );
    }

    private static TreeNode sampleTree() {
        return new TreeNode(8,
                new TreeNode(4, new TreeNode(2), new TreeNode(6)),
                new TreeNode(10, null, new TreeNode(14)));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void inorderListContainsExpectedValueAtRank(TreeNode root, int k, int expected) {
        List<Integer> values = new ArrayList<>();
        new KthSmallestElementInBST().midSort(values, root);
        assertEquals(expected, values.get(k - 1));
    }

    @ParameterizedTest
    @MethodSource("cases")
    void findsValueWithEarlyReturn(TreeNode root, int k, int expected) {
        assertEquals(expected, new KthSmallestElementInBST().kthSmallest(root, k));
    }

    @Test
    void resetsCountBetweenQueries() {
        KthSmallestElementInBST solver = new KthSmallestElementInBST();
        TreeNode root = sampleTree();
        assertEquals(6, solver.kthSmallest(root, 3));
        assertEquals(2, solver.kthSmallest(root, 1));
    }
}
