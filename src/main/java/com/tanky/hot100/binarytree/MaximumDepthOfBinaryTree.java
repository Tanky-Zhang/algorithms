package com.tanky.hot100.binarytree;

public class MaximumDepthOfBinaryTree {
    public int maxDepth(TreeNode root) {
        //throw new UnsupportedOperationException("待实现");
        if(root==null){
         return 0;
        }

        return 1+Math.max(maxDepth(root.left),maxDepth(root.right));
    }
}
