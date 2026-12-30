package problems;

import problems.datastructures.ListNode;

public class Problem19RemoveNthNodeFromEndOfList {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp=head;
        int total=0;
        while(temp!=null) {
            total++;
            temp=temp.next;
        }
        int tempCount=total;
        temp=head;
        ListNode prev=null;
        while(temp!=null && tempCount>n) {
            prev=temp;
            temp=temp.next;
            tempCount--;
        }
        if (temp==head) {
            head=head.next;
            temp.next=null;
        } else {
            prev.next=temp.next;
            temp.next=null;
        }
        return head;
    }
}
