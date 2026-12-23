package com.tanky.hot100.binarytree;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvertBinaryTreeTest {
    private final InvertBinaryTree solution = new InvertBinaryTree();

    @Test
    void handlesEmptyTree() {
        assertNull(solution.invertTree(null));
    }

    @Test
    void handlesSingleNode() {
        assertTree(solution.invertTree(new TreeNode(1)), new TreeNode(1));
    }

    @Test
    void mirrorsBothLevelsOfAnAsymmetricTree() {
        TreeNode root = new TreeNode(4,
                new TreeNode(2, new TreeNode(1), null),
                new TreeNode(7, new TreeNode(6), new TreeNode(9)));
        TreeNode expected = new TreeNode(4,
                new TreeNode(7, new TreeNode(9), new TreeNode(6)),
                new TreeNode(2, null, new TreeNode(1)));
        assertTree(solution.invertTree(root), expected);
    }

    private void assertTree(TreeNode actual, TreeNode expected) {
        if (expected == null) {
            assertNull(actual);
            return;
        }
        assertNotNull(actual);
        assertEquals(expected.val, actual.val);
        assertTree(actual.left, expected.left);
        assertTree(actual.right, expected.right);
    }
}
