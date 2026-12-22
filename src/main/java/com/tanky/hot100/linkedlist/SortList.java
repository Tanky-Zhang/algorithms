package com.tanky.hot100.linkedlist;

public class SortList {
    public ListNode sortList(ListNode head) {
        //throw new UnsupportedOperationException("待独立实现：148. 排序链表");
        return mergeSort(head);
    }

    public ListNode mergeSort(ListNode head){

      if(head==null||head.next==null){
        return head;
      }

      int n=0;

      ListNode current=head;

      while(current!=null){
        n++;
        current=current.next;
      }

      current=head;

      int step=n/2-1;

      while(step>0){
        current=current.next;
        step--;
      }

      ListNode afterNode=current.next;
      current.next=null;

      ListNode be=mergeSort(head);
      ListNode af=mergeSort(afterNode);

      ListNode newHead=new ListNode(0);

      ListNode curr=newHead;
      while(be!=null&&af!=null){

        if(be.val<af.val){

           curr.next=be;
           be=be.next;
        }else{
          curr.next=af;
          af=af.next;
        }
       curr=curr.next;
      }

      if(be!=null){
        curr.next=be;
      }
      if(af!=null){
        curr.next=af;
      }

      return newHead.next;

    }


}
