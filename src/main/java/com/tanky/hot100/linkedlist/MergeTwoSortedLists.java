package com.tanky.hot100.linkedlist;

public class MergeTwoSortedLists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        //throw new UnsupportedOperationException("待实现");
        
        ListNode dumpy=new ListNode(0);
        ListNode tail=dumpy;
        
        while(list1!=null&&list2!=null){
        
          if(list1.val>list2.val){
          
            tail.next=list2;
            list2=list2.next;
          
          }else{
          
            tail.next=list1;
            list1=list1.next;
          
          }
          
          tail=tail.next;
        
        }
        
        
        while(list1!=null){
        
          tail.next=list1;
          tail=tail.next;
          list1=list1.next;
        
        }
        
         while(list2!=null){
        
          tail.next=list2;
          tail=tail.next;
          list2=list2.next;
        
        }
        
        return dumpy.next;
        
    }
}
