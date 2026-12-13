package com.tanky.hot100.linkedlist;

public class AddTwoNumbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        //throw new UnsupportedOperationException("待实现");
        ListNode dumpy=new ListNode(0);
        ListNode tail=dumpy;
        
        int next=0;
        
        while(l1!=null&&l2!=null){
        
           int total=l1.val+l2.val+next;
         
           int curr=total%10;
         
           next=total/10;
         
           tail.next=new ListNode(curr);
       
           l1=l1.next;
           l2=l2.next;
           tail=tail.next;
        }
        
        while(l1!=null){
        
           int total=l1.val+next;
         
           int curr=total%10;
         
           next=total/10;
         
           tail.next=new ListNode(curr);
       
           l1=l1.next;
           tail=tail.next;
        
        }
        
        while(l2!=null){
        
           int total=l2.val+next;
         
           int curr=total%10;
         
           next=total/10;
         
           tail.next=new ListNode(curr);
       
           l2=l2.next;
           tail=tail.next;
        
        }
        
        if(next!=0){
         tail.next=new ListNode(next);
        }
        
        return dumpy.next;
        
    }
}
