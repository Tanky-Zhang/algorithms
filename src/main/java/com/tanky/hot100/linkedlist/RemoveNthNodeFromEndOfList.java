package com.tanky.hot100.linkedlist;

public class RemoveNthNodeFromEndOfList {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        //throw new UnsupportedOperationException("待独立实现：19. 删除链表的倒数第 N 个结点");
        
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        
        ListNode current=head;
        
        int length=0;
        
        while(current!=null){
        
          length++;
          current=current.next;
        
        }
        
        int delIndex=length-n;
        
        int p=1;
        
        current=dummy;
        
        while(p<=delIndex){
          current=current.next;
          p++;
        }
        
        current.next=current.next.next;
        
        return dummy.next;
        
    }
    
    
    public ListNode removeNthFromEndOnePass(ListNode head, int n) {
    // 快慢指针一次遍历
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        
        ListNode slow=dummy;
        ListNode fast=dummy;
        
        for(int i=0;i<=n;i++){     
          fast=fast.next;    
        }
        
        while(fast!=null){
         
         slow=slow.next;
         fast=fast.next;
        
        }
        
        slow.next=slow.next.next;
        
        return dummy.next;
    
    
    }
}
