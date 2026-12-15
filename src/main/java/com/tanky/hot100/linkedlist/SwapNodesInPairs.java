package com.tanky.hot100.linkedlist;

public class SwapNodesInPairs {
    public ListNode swapPairs(ListNode head) {
        //throw new UnsupportedOperationException("待独立实现：24. 两两交换链表中的节点");
        
        ListNode dumpy=new ListNode(0,head);
        
        ListNode prev=dumpy;
        
        while(prev.next!=null&&prev.next.next!=null){
        
          ListNode nextPair=prev.next.next.next;
          
          ListNode first=prev.next;
          
          ListNode second=prev.next.next;
          
          second.next=first;
          
          first.next=nextPair;
          
          prev.next=second;
          
          prev=first;
        
        }
        
        return dumpy.next;
        
    }
}
