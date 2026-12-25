package com.tanky.hot100.binarytree;

/** 114. 二叉树展开为链表 */
public class FlattenBinaryTree {
    public void flatten(TreeNode root) {

        falttenTreeNode(root);
    }
    
    
    public TreeNode falttenTreeNode(TreeNode node){
    
        if(node==null){
           
           return null;
        
        }
        
        TreeNode orginal=node.right;
        
        node.right=falttenTreeNode(node.left);
        
        node.left=null;
        
        TreeNode tail=node;
        
        while(tail.right!=null){
           tail=tail.right;
        }
        
        tail.right=falttenTreeNode(orginal);
        
        return node;
    
    }
}
