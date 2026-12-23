package com.tanky.hot100.binarytree;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SymmetricTreeTest {
    private final SymmetricTree solution = new SymmetricTree();

    @Test
    void singleNodeIsSymmetric() {
        assertTrue(solution.isSymmetric(new TreeNode(1)));
    }

    @Test
    void recognizesMirroredBranches() {
        TreeNode left = new TreeNode(2, new TreeNode(3), new TreeNode(4));
        TreeNode right = new TreeNode(2, new TreeNode(4), new TreeNode(3));
        assertTrue(solution.isSymmetric(new TreeNode(1, left, right)));
    }

    @Test
    void rejectsMatchingValuesInDifferentPositions() {
        TreeNode left = new TreeNode(2, null, new TreeNode(3));
        TreeNode right = new TreeNode(2, null, new TreeNode(3));
        assertFalse(solution.isSymmetric(new TreeNode(1, left, right)));
    }

    @Test
    void rejectsDifferentValuesAtMirroredPositions() {
        TreeNode left = new TreeNode(2, new TreeNode(3), null);
        TreeNode right = new TreeNode(2, null, new TreeNode(4));
        assertFalse(solution.isSymmetric(new TreeNode(1, left, right)));
    }
}
