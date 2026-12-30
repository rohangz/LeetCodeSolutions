package problems;

import problems.datastructures.ListNode;

import java.util.ArrayList;
import java.util.List;

public class Problem25ReverseNodesInKGroup {
    private static class ReverseResult {
        ListNode head;
        ListNode tail;
        ListNode nextHead;

        public ReverseResult(ListNode head, ListNode tail, ListNode nextHead) {
            this.head = head;
            this.tail = tail;
            this.nextHead = nextHead;

        }
    }

    private int calculateLength(ListNode head) {
        int count = 0;
        while (head != null) {
            ++count;
            head = head.next;
        }
        return count;
    }

    private ReverseResult reverseLinkList(ListNode head, int k) {
        ListNode prev = null;
        ListNode next = null;
        ListNode currHead = head;
        int count = 0;
        while (currHead != null && count < k) {
            next = currHead.next;
            currHead.next = prev;
            prev = currHead;
            currHead = next;
            count++;
        }
        return new ReverseResult(prev, head, next);
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (k == 1) {
            return head;
        }
        ArrayList<ReverseResult> reverseResults = new ArrayList<>();
        ReverseResult reverseResult = null;
        ListNode currentHead = head;
        int length = calculateLength(head);
        while (k <= length) {
            reverseResult = reverseLinkList(currentHead, k);
            length = length - k;
            reverseResults.add(reverseResult);
            currentHead = reverseResult.nextHead;
        }
        if (reverseResult == null) {
            return null;
        }
        if (reverseResult.nextHead != null) {
            ListNode tempHead = reverseResult.nextHead;
            while (tempHead.next != null) {
                tempHead = tempHead.next;
            }
            reverseResults.add(new ReverseResult(reverseResult.nextHead, tempHead, null));
        }
        ListNode finalHead = null;
        for (int i = 0; i < reverseResults.size(); i++) {
            if (i == 0) {
                finalHead = reverseResults.get(i).head;
            }
            if (i != reverseResults.size() - 1) {
                reverseResults.get(i).tail.next = reverseResults.get(i + 1).head;
            } else {
                reverseResults.get(i).tail.next = null;
            }
        }
        return finalHead;
    }
}
