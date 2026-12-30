import java.util.*;

public class Problem973KClosestPointsToOrigin {
    public int[][] kClosest(int[][] points, int k) {
        List<int []> resultPoints = new ArrayList<>();
        PriorityQueue<int []> minHeap = new PriorityQueue<>(new Comparator<>() {
            @Override
            public int compare(int []a, int []b) {
                double dA=distance(a);
                double dB=distance(b);
                if (dA<dB) {
                    return -1;
                } else if (dA==dB) {
                    return 0;
                } else {
                    return 1;
                }
            }
            private double distance(int []a) {
                return Math.sqrt((Math.pow(a[0], 2) + Math.pow(a[1], 2)));
            }
        });
        for (int []p: points) {
            minHeap.offer(p);
        }
        for(int i=0;i<k && minHeap.size()!=0;i++) {
            resultPoints.add(minHeap.poll());
        }
        int [][]result = new int[resultPoints.size()][2];
        for(int i=0;i<resultPoints.size();i++) {
            result[i][0]=resultPoints.get(i)[0];
            result[i][1]=resultPoints.get(i)[1];
        }
        return result;
    }
}
