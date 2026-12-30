package problems;

import java.util.*;

public class Problem146LruCache {

    public static class LRUCache {
        private final HashMap<Integer, LinkNode> nodeMap;
        private final int capacity;
        private final DoublyLinkList doublyLinkList;

        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.nodeMap = new HashMap<>();
            this.doublyLinkList = new DoublyLinkList();
        }

        public int get(int key) {
            if (nodeMap.get(key) == null) {
                return -1;
            }
            LinkNode node = nodeMap.get(key);
            this.doublyLinkList.reOrderList(node);
            return node.val;
        }

        public void put(int key, int value) {
            LinkNode node = this.nodeMap.get(key);
            if (node != null) {
                node.key = key;
                node.val = value;
                this.doublyLinkList.reOrderList(node);
            } else {
                if (this.nodeMap.size() == capacity) {
                    LinkNode removed = this.doublyLinkList.removeAtEnd();
                    this.nodeMap.remove(removed.key);
                }
                LinkNode insertedNode = this.doublyLinkList.insert(key, value);
                this.nodeMap.put(key, insertedNode);
            }
        }

        private static class LinkNode {
            int key;
            int val;
            LinkNode next;
            LinkNode prev;

            public LinkNode(int key, int val) {
                this.key = key;
                this.val = val;
                this.next = null;
                this.prev = null;
            }
        }

        private static class DoublyLinkList {
            LinkNode start;
            LinkNode end;

            public DoublyLinkList() {
                this.start = null;
                this.end = null;
            }

            public LinkNode insert(int key, int val) {
                LinkNode node = new LinkNode(key, val);
                if (start == null) {
                    start = node;
                    end = node;
                } else {
                    start.prev = node;
                    node.next = start;
                    start = node;
                }
                return node;
            }

            public void reOrderList(LinkNode node) {
                if (node == start) {
                    return;
                }
                if (node == end) {
                    LinkNode newStart = end;
                    end = end.prev;
                    end.next = null;
                    newStart.next = start;
                    start.prev = newStart;
                    newStart.prev = null;
                    start = newStart;
                    return;
                }
                LinkNode prev = node.prev;
                LinkNode next = node.next;
                prev.next = next;
                next.prev = prev;
                node.next = start;
                start.prev = node;
                start = node;
            }

            public LinkNode removeAtEnd() {
                LinkNode nodeToBeRemoved = end;
                if (start == end) {
                    start = null;
                    end = null;
                    return nodeToBeRemoved;
                }
                end = end.prev;
                end.next = null;
                nodeToBeRemoved.prev = null;
                return nodeToBeRemoved;
            }
        }
    }
}
