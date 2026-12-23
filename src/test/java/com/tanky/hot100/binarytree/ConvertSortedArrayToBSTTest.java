package com.tanky.hot100.binarytree;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;

class ConvertSortedArrayToBSTTest {
    static Stream<int[]> inputs() {
        return Stream.of(new int[]{0}, new int[]{1, 3}, new int[]{-10, -3, 0, 5, 9},
                new int[]{-4, -3, -2, -1, 0, 1, 2, 3});
    }

    @ParameterizedTest
    @MethodSource("inputs")
    void preservesSortedValuesAndBalancesEveryNode(int[] nums) {
        int[] expected = nums.clone();
        TreeNode root = new ConvertSortedArrayToBST().sortedArrayToBST(nums);
        List<Integer> values = new ArrayList<>();
        checkHeight(root, values);
        assertArrayEquals(expected, values.stream().mapToInt(Integer::intValue).toArray());
    }

    private int checkHeight(TreeNode node, List<Integer> values) {
        if (node == null) return 0;
        int left = checkHeight(node.left, values);
        values.add(node.val);
        int right = checkHeight(node.right, values);
        assertTrue(Math.abs(left - right) <= 1, "节点 " + node.val + " 的左右子树高度差超过 1");
        return 1 + Math.max(left, right);
    }
}
