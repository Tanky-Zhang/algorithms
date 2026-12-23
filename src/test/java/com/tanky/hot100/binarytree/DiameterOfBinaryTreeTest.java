package com.tanky.hot100.binarytree;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DiameterOfBinaryTreeTest {
    private final DiameterOfBinaryTree solution = new DiameterOfBinaryTree();

    @Test
    void singleNodeHasNoEdges() {
        assertEquals(0, solution.diameterOfBinaryTree(new TreeNode(1)));
    }

    @Test
    void countsEdgesAlongASingleBranch() {
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null));
        assertEquals(2, solution.diameterOfBinaryTree(root));
    }

    @Test
    void longestPathCanCrossTheRoot() {
        TreeNode root = new TreeNode(1, new TreeNode(2, new TreeNode(4), new TreeNode(5)), new TreeNode(3));
        assertEquals(3, solution.diameterOfBinaryTree(root));
    }

    @Test
    void longestPathCanStayInsideASubtree() {
        TreeNode left = new TreeNode(2, new TreeNode(3, new TreeNode(4), null),
                new TreeNode(5, null, new TreeNode(6)));
        assertEquals(4, solution.diameterOfBinaryTree(new TreeNode(1, left, null)));
    }
}
