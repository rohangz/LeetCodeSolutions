package problems;

import java.util.*;

public class Problem621TaskScheduler {
    private static class AvailableJob {
        int count;
        int futureTime;
    }

    public int leastInterval(char[] tasks, int n) {
        int[] charCounts = new int[26];
        Arrays.fill(charCounts, 0);
        for (char task : tasks) {
            charCounts[task - 'A']++;
        }
        PriorityQueue<Integer> maxHeap = new PriorityQueue<Integer>(Comparator.reverseOrder());
        for (int charCount : charCounts) {
            if (charCount != 0) {
                maxHeap.offer(charCount);
            }
        }
        Queue<AvailableJob> queue = new LinkedList<>();
        int time = 0;
        while (!maxHeap.isEmpty() || !queue.isEmpty()) {
            if (maxHeap.isEmpty()) {
                time = queue.peek().futureTime;
            }
            if (!queue.isEmpty() && queue.peek().futureTime == time) {
                maxHeap.offer(queue.poll().count);
            }
            Integer topCount = maxHeap.poll();
            if (topCount != null && topCount > 1) {
                AvailableJob job = new AvailableJob();
                job.count = topCount - 1;
                job.futureTime = time + n + 1;
                queue.add(job);
            }
            time++;
        }
        return time;
    }
    /*
    // [n = 1] [A A A A B C D G]
    // at t = 0 [(A,4), (B,1), (C,1), (D,1), (G,1)] []
    // at t=1 A -> (B,1) (C,1) (D,1) (G,1) [(A,3, 3)]
    // at t=2 A,B (C,1) (D,1) (G,1) [A, 3, 3]
    // at t=3 A,B (A, 3) (C, 1) (D, 1) (G,1), []
    // at t=3 A,B,A (C,1) (D,1) (G,1) [(A,2,5)]
    // at t=4 A,B,A,C (D,1) (G,1) [(A,2,5)]
    // at t=5 A,B,A,C (A, 2) (D,1) (G,1) []
    // at t=5 A,B,A,C,A (D,1) (G,1) [(A,1,7)]
    // at t=6 A,B,A,C,A,D (G,1) [(A, 1, 7)]
    // at t=7 A,B,A,C,A,D (A, 1) (G,1)
    // at t=7 A,B,A,C,A,D,A (G,1)
    // at t=8 A,B,A,C,A,D,A,G,
     */
}
