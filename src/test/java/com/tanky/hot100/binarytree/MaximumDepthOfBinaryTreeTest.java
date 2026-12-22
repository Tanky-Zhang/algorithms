package com.tanky.hot100.binarytree;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MaximumDepthOfBinaryTreeTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(null, 0),
                Arguments.of(new TreeNode(7), 1),
                Arguments.of(new TreeNode(2, new TreeNode(1), new TreeNode(3)), 2),
                Arguments.of(new TreeNode(3, new TreeNode(9),
                        new TreeNode(20, new TreeNode(15), new TreeNode(7))), 3),
                Arguments.of(new TreeNode(1, new TreeNode(2, new TreeNode(3), null),
                        new TreeNode(4)), 3),
                Arguments.of(new TreeNode(1, null, new TreeNode(2, null,
                        new TreeNode(3, null, new TreeNode(4)))), 4)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void countsNodesOnLongestRootToLeafPath(TreeNode root, int expected) {
        assertEquals(expected, new MaximumDepthOfBinaryTree().maxDepth(root));
    }
}
