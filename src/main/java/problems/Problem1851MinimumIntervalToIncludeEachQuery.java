package problems;

import java.util.*;

public class Problem1851MinimumIntervalToIncludeEachQuery {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int []temp = new int[queries.length];
        for(int i=0;i<temp.length;i++) {
            temp[i]=queries[i];
        }
        Arrays.sort(temp);
        Arrays.sort(intervals, new Comparator<>() {
            public int compare(int []a, int []b) {
                if (a[0]==b[0]) {
                    return a[1]-b[1];
                }
                return a[0]-b[0];
            }
        });
        PriorityQueue<int []> heap = new PriorityQueue<>(new Comparator<>() {
            public int compare(int []a, int []b) {
                int sA=a[1]-a[0]+1;
                int sB=b[1]-b[0]+1;
                if (sA!=sB) {
                    return sA-sB;
                }
                return a[1]-b[1];
            }
        });
        int j=0;
        Map<Integer, Integer> resultMap = new HashMap<>();
        for(int q: temp) {
            while(j<intervals.length && intervals[j][0]<=q) {
                heap.offer(intervals[j]);
                j++;
            }
            while(!heap.isEmpty() && heap.peek()[1]<q) {
                heap.poll();
            }
            resultMap.put(q, heap.isEmpty()?-1:(heap.peek()[1]-heap.peek()[0]+1));
        }
        int []result = new int[queries.length];
        for(int i=0;i<queries.length;i++) {
            result[i]=resultMap.get(queries[i]);
        }
        return result;
    }
}
