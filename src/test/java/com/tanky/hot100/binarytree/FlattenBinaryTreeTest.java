package com.tanky.hot100.binarytree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class FlattenBinaryTreeTest {
    private final FlattenBinaryTree solution = new FlattenBinaryTree();

    @Test
    void emptyTree() {
        solution.flatten(null);
    }

    @Test
    void singleNode() {
        TreeNode root = new TreeNode(1);
        solution.flatten(root);
        assertChain(root, root);
    }

    @Test
    void bothSubtrees() {
        TreeNode three = new TreeNode(3);
        TreeNode four = new TreeNode(4);
        TreeNode two = new TreeNode(2, three, four);
        TreeNode six = new TreeNode(6);
        TreeNode five = new TreeNode(5, null, six);
        TreeNode root = new TreeNode(1, two, five);

        solution.flatten(root);

        assertChain(root, root, two, three, four, five, six);
    }

    private void assertChain(TreeNode current, TreeNode... expected) {
        for (TreeNode node : expected) {
            assertSame(node, current);
            assertNull(current.left);
            current = current.right;
        }
        assertNull(current);
    }
}
