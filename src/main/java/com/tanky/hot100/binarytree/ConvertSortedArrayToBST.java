package com.tanky.hot100.binarytree;

public class ConvertSortedArrayToBST {
    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        // TODO 1：递归构造左半段，把返回的节点赋给 root.left
        root.left=build(nums,left,mid-1);
        // TODO 2：递归构造右半段，把返回的节点赋给 root.right
        root.right=build(nums,mid+1,right);
        return root;
    }
}
