package com.tanky.hot100.binarytree;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BinaryTreeLevelOrderTraversalTest {
    private final BinaryTreeLevelOrderTraversal solution = new BinaryTreeLevelOrderTraversal();

    @Test
    void emptyTreeHasNoLevels() {
        assertEquals(List.of(), solution.levelOrder(null));
    }

    @Test
    void singleNodeFormsOneLevel() {
        assertEquals(List.of(List.of(7)), solution.levelOrder(new TreeNode(7)));
    }

    @Test
    void groupsSparseTreeFromLeftToRight() {
        TreeNode left = new TreeNode(9, null, new TreeNode(5));
        TreeNode right = new TreeNode(20, new TreeNode(15), new TreeNode(7));
        assertEquals(List.of(List.of(3), List.of(9, 20), List.of(5, 15, 7)),
                solution.levelOrder(new TreeNode(3, left, right)));
    }
}
