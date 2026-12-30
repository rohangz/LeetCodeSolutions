package problems.datastructures;

import java.util.Comparator;
import java.util.PriorityQueue;

@SuppressWarnings("DataFlowIssue")
public class MedianFinder {

    private final PriorityQueue<Integer> maxHeap;
    private final PriorityQueue<Integer> minHeap;
    private double median;

    public MedianFinder() {
        maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        minHeap = new PriorityQueue<>();
    }

    private boolean numBelongsToLeft(int num) {
        return maxHeap.isEmpty() || num <= maxHeap.peek();
    }

    private void addNumToCorrectHeap(int num) {
        int diff = maxHeap.size() - minHeap.size();
        if (diff == 0) {
            if (numBelongsToLeft(num)) {
                maxHeap.offer(num);
            } else {
                minHeap.offer(num);
                maxHeap.offer(minHeap.poll());
            }
        } else {
            if (numBelongsToLeft(num)) {
                maxHeap.offer(num);
                minHeap.offer(maxHeap.poll());
            } else {
                minHeap.offer(num);
            }
        }
    }

    private void calcMedian() {
        int total = maxHeap.size() + minHeap.size();
        if (total % 2 == 0) {
            median = (maxHeap.peek() + minHeap.peek()) / 2.0;
        } else {
            median = maxHeap.peek();
        }
    }

    public void addNum(int num) {
        addNumToCorrectHeap(num);
        calcMedian();
    }

    public double findMedian() {
        return median;
    }
}