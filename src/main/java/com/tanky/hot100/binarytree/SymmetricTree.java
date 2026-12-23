package com.tanky.hot100.binarytree;

public class SymmetricTree {
    public boolean isSymmetric(TreeNode root) {
        //throw new UnsupportedOperationException("待实现：101. 对称二叉树");
        if(root==null){
           return true;
        }
        
       return isMirror(root.left,root.right);
    }
    
    public boolean isMirror(TreeNode left,TreeNode right){
     
        if(left==null&&right==null){
           
           return true;
          
        }
        
        if(left==null||right==null){
        
          return false;
        }
        
        if(left.val==right.val&&isMirror(left.left,right.right)&&isMirror(left.right,right.left)){
        
          return true;
        }
        
        return false;
    
    }
}
