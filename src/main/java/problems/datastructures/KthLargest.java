package problems.datastructures;

import java.util.PriorityQueue;

class KthLargest {

    private final PriorityQueue<Integer> minHeap;
    private final int k;
    public KthLargest(int k, int[] nums) {
        this.minHeap=new PriorityQueue<>();
        this.k=k;
        for(int n : nums) {
            this.updateMinHeap(n);
        }
    }
    
    private int updateMinHeap(int val) {
        if (minHeap.size()<k) {
            minHeap.offer(val);
        } else {
            if (val>minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(val);
            }
        }
        return minHeap.peek();
    }
    
    public int add(int val) {
       return updateMinHeap(val);
    }


}
