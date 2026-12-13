package com.tanky.hot100.linkedlist;
import java.util.List;
import java.util.ArrayList;


public class PalindromeLinkedList {
    public boolean isPalindrome(ListNode head) {
        //throw new UnsupportedOperationException("待实现");
        
        List<Integer> nodeList = new ArrayList<>();
        while(head!=null){
          nodeList.add(head.val);
          head=head.next;
        }
        
        int left=0;
        int right=nodeList.size()-1;
        
        while(left<=right){
           
           if(!nodeList.get(left).equals(nodeList.get(right))){
             return false;
           }
           
           left++;
           right--;
        
        }
        
        return true;        
        
    }
}
