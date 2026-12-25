package com.tanky.hot100.binarytree;

import java.util.List;

import java.util.Deque;
import java.util.ArrayDeque;
import java.util.ArrayList;

/** 199. 二叉树的右视图 */
public class BinaryTreeRightSideView {
    public List<Integer> rightSideView(TreeNode root) {
        //throw new UnsupportedOperationException("等待实现");
        
        List<Integer> res=new ArrayList<>();
        
        if(root==null){
          return res;
        }
        
        Deque<TreeNode> queue=new ArrayDeque<>();
        
        queue.offerLast(root);
        
        
        while(!queue.isEmpty()){
        
          int size=queue.size();
          
          for(int i=0;i<size;i++){
          
            TreeNode node=queue.pollFirst();
            
            if(node.left!=null){
              queue.offerLast(node.left);
            }
            
            if(node.right!=null){
              queue.offerLast(node.right);
            }
            
            if(i==size-1){
              res.add(node.val);
            }
          
          }
        
        
        }
        
        return res;
        
        
        
    }
}
