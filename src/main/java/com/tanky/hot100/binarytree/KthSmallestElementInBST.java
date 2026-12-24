package com.tanky.hot100.binarytree;

import java.util.ArrayList;
import java.util.List;

public class KthSmallestElementInBST {
    public int count = 0;

    public int kthSmallest(TreeNode root, int k) {
        // List<Integer> nodeList = new ArrayList<>();
        // midSort(nodeList, root);
        // return nodeList.get(k - 1);

        count = 0;
        TreeNode node = kthSmallestOptimized(root, k);
        return node.val;
    }

    public void midSort(List<Integer> nodeList, TreeNode node) {
        if (node == null) {
            return;
        }

        midSort(nodeList, node.left);
        nodeList.add(node.val);
        midSort(nodeList, node.right);
    }

    public TreeNode kthSmallestOptimized(TreeNode node, int k) {
        if (node == null) {
            return null;
        }

        TreeNode leftNode = kthSmallestOptimized(node.left, k);
        if (leftNode != null) {
            return leftNode;
        }

        count++;
        if (count == k) {
            return node;
        }

        TreeNode rightNode = kthSmallestOptimized(node.right, k);
        if (rightNode != null) {
            return rightNode;
        }

        return null;
    }
}
