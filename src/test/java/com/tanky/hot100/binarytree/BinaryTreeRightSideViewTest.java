package com.tanky.hot100.binarytree;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BinaryTreeRightSideViewTest {
    private final BinaryTreeRightSideView solution = new BinaryTreeRightSideView();

    @Test
    void emptyTree() {
        assertEquals(List.of(), solution.rightSideView(null));
    }

    @Test
    void bothSubtreesReachLastLevel() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2, null, new TreeNode(5)),
                new TreeNode(3, null, new TreeNode(4)));
        assertEquals(List.of(1, 3, 4), solution.rightSideView(root));
    }

    @Test
    void leftSubtreeReachesDeeper() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), null), new TreeNode(3));
        assertEquals(List.of(1, 3, 4), solution.rightSideView(root));
    }
}
