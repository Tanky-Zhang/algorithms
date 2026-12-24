package com.tanky.hot100.binarytree;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidateBinarySearchTreeTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new TreeNode(2, new TreeNode(1), new TreeNode(3)), true),
                Arguments.of(new TreeNode(5, new TreeNode(1),
                        new TreeNode(4, new TreeNode(3), new TreeNode(6))), false),
                Arguments.of(new TreeNode(5, new TreeNode(1),
                        new TreeNode(7, new TreeNode(4), new TreeNode(8))), false),
                Arguments.of(new TreeNode(5, new TreeNode(3, null, new TreeNode(6)),
                        new TreeNode(8)), false),
                Arguments.of(new TreeNode(2, new TreeNode(2), null), false),
                Arguments.of(new TreeNode(0, new TreeNode(Integer.MIN_VALUE),
                        new TreeNode(Integer.MAX_VALUE)), true),
                Arguments.of(new TreeNode(Integer.MIN_VALUE), true)
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void validatesOrderingThroughoutTheTree(TreeNode root, boolean expected) {
        assertEquals(expected, new ValidateBinarySearchTree().isValidBST(root));
    }
}
