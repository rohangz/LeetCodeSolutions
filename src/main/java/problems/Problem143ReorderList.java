package problems;

import problems.datastructures.ListNode;

import java.util.List;

public class Problem143ReorderList {

    private ReOrderResult reOrderListUsingRecursion(ListNode head, ListNode current) {
        if (current.next == null) {
            ListNode headNext = head.next;
            head.next = current;
            return new ReOrderResult(false, headNext, current);
        }
        ReOrderResult reOrderResult = reOrderListUsingRecursion(head, current.next);
        if (reOrderResult.isReOrderingCompleted) {
            return reOrderResult;
        }
        ListNode newCurrentNode = reOrderResult.currentNode;
        ListNode lastReOrderedNode = reOrderResult.lastReOrderedNode;
        if (newCurrentNode == current || newCurrentNode.next == current) {
            lastReOrderedNode.next = newCurrentNode;
            current.next = null;
            return new ReOrderResult(true, current, current);
        }
        ListNode newCurrentNext = newCurrentNode.next;
        newCurrentNode.next = current;
        lastReOrderedNode.next = newCurrentNode;
        return new ReOrderResult(false, newCurrentNext, current);
    }

    public void reorderWithoutExtraSpace(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode prev = null;
        ListNode currentHead2 = slow.next;
        slow.next = null;
        while (currentHead2 != null) {
            ListNode temp = currentHead2.next;
            currentHead2.next = prev;
            prev = currentHead2;
            currentHead2 = temp;
        }
        ListNode firstHead = head;
        ListNode secondHead = prev;
        while (secondHead != null) {
            ListNode temp1 = firstHead.next;
            ListNode temp2 = secondHead.next;
            firstHead.next = secondHead;
            secondHead.next = temp1;
            firstHead = temp1;
            secondHead = temp2;
        }
    }

    public void reorderList(ListNode head) {
        if (head != null && head.next != null) {
            reOrderListUsingRecursion(head, head.next);
        }
    }

    private static class ReOrderResult {
        boolean isReOrderingCompleted;
        ListNode currentNode;
        ListNode lastReOrderedNode;

        public ReOrderResult(boolean isReOrderingCompleted, ListNode currentNode, ListNode lastReOrderedNode) {
            this.isReOrderingCompleted = isReOrderingCompleted;
            this.currentNode = currentNode;
            this.lastReOrderedNode = lastReOrderedNode;
        }
    }
}
