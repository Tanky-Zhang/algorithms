package com.tanky.hot100.linkedlist;

public class ReverseLinkedList {
    public ListNode reverseList(ListNode head) {
        // TODO：反转节点的 next 连接，返回新的头节点。
        //throw new UnsupportedOperationException("待独立实现：206. 反转链表");
        ListNode pre=null;
        ListNode current=head;
        
        while(current!=null){
        
          ListNode next=current.next;
          
          current.next=pre;
        
          pre=current;
          
          current=next;
        }
        
        return pre;
        
    }
}
