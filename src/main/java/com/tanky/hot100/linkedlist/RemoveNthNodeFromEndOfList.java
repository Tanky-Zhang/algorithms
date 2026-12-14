package com.tanky.hot100.linkedlist;

public class RemoveNthNodeFromEndOfList {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        //throw new UnsupportedOperationException("待独立实现：19. 删除链表的倒数第 N 个结点");
        
        ListNode dumpy=new ListNode(0);
        dumpy.next=head;
        
        ListNode current=dumpy;
        
        int length=0;
        
        while(current!=null){
        
          lenght++;
          current=current.next;
        
        }
        
        int delIndex=lenght-n;
        
        
        
        
        
    }
}
