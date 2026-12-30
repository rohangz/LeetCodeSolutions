package problems;

import problems.datastructures.ListNode;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Problem23MergeKSortedLinkLists {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(Comparator.comparingInt(o -> o.val));
        ListNode head = null, tail = null;
        for (ListNode listNode : lists) {
            if (listNode != null) {
                minHeap.add(listNode);
            }
        }
        while (!minHeap.isEmpty()) {
            ListNode node = minHeap.poll();
            ListNode mergedNode = new ListNode(node.val);
            if (head == null) {
                head = mergedNode;
                tail = mergedNode;
            } else {
                tail.next = mergedNode;
                tail = mergedNode;
            }
            if (node.next != null) {
                minHeap.add(node.next);
            }
        }
        return head;
    }
}
