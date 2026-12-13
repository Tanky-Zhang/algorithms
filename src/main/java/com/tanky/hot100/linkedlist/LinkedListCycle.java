package com.tanky.hot100.linkedlist;
import java.util.Set;
import java.util.HashSet;

public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        //throw new UnsupportedOperationException("待实现");
        Set<ListNode> nodeList=new HashSet<>();
        
        while(head!=null){
        
          if(nodeList.contains(head)){
            
            return true;
            
          }
          
          nodeList.add(head);
          
          head=head.next;
        
        }
        
        return false;
        
        
    }
    
    public boolean hasCycleTwoPointers(ListNode head){
    
    
        ListNode slow=head;
        ListNode fast=head;
        
        while(fast!=null&&fast.next!=null){
        
        fast=fast.next.next;
        if(fast==slow){
          return true;
        }
        slow=slow.next;
        }
        
        return false;
    
    }
}
