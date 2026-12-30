package problems;

import java.util.Arrays;
import java.util.Comparator;

public class Problem435NonOverlappingIntervals {

    public int eraseOverlapIntervals(int[][] intervals) {
        int totalCount = 0;
        Arrays.sort(intervals, (o1, o2) -> {
            if (o1[0] == o2[0]) {
                return o1[1] - o2[1];
            }
            return o1[0] - o2[0];
        });
        int prevEnd = intervals[0][1];
        int i = 1;
        while (i < intervals.length) {
            if (intervals[i][0] < prevEnd) {
                prevEnd = Math.min(prevEnd, intervals[i][1]);
                totalCount++;
            } else {
                prevEnd = intervals[i][1];
            }
            i++;
        }
        return totalCount;
    }
}
