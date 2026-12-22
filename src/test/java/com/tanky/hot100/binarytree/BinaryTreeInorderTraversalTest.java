package com.tanky.hot100.binarytree;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BinaryTreeInorderTraversalTest {
    @Test
    void returnsIndependentResultsOnConsecutiveCalls() {
        BinaryTreeInorderTraversal traversal = new BinaryTreeInorderTraversal();
        List<Integer> first = traversal.inorderTraversal(new TreeNode(7));
        List<Integer> second = traversal.inorderTraversal(null);

        assertEquals(List.of(7), first);
        assertEquals(List.of(), second);
    }

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(null, List.of()),
                Arguments.of(new TreeNode(7), List.of(7)),
                Arguments.of(new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null)),
                        List.of(1, 3, 2)),
                Arguments.of(new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null),
                        List.of(3, 2, 1)),
                Arguments.of(new TreeNode(4, new TreeNode(9), new TreeNode(-1)),
                        List.of(9, 4, -1)),
                Arguments.of(new TreeNode(2, new TreeNode(2), new TreeNode(2)),
                        List.of(2, 2, 2))
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void visitsLeftSubtreeThenRootThenRightSubtree(TreeNode root, List<Integer> expected) {
        assertEquals(expected, new BinaryTreeInorderTraversal().inorderTraversal(root));
    }
}
