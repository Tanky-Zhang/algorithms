package com.tanky.hot100.linkedlist;
import java.util.Set;
import java.util.HashSet;

public class LinkedListCycleII {
    public ListNode detectCycle(ListNode head) {
       
        Set<ListNode> nodeSet=new HashSet<>();
        
        while(head!=null){
        
          if(nodeSet.contains(head)){
          
            return head;
          
          }
          
          nodeSet.add(head);
          
          head=head.next;
        
        }
        
        return null;
      
    }
}
