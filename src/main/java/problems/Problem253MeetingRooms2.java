package problems;

import java.util.*;

public class Problem253MeetingRooms2 {

    public int minMeetingRooms(int[][] intervals) {
        int[] start = new int[intervals.length];
        int[] end = new int[intervals.length];
        for (int k=0;k<intervals.length;k++) {
            start[k] = intervals[k][0];
            end[k] = intervals[k][1];
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int i = 0, j = 0, maxMeetings = 0;
        int currentMeetingCount = 0;
        while (i < start.length && j < end.length) {
            if (start[i] < end[j]) {
                currentMeetingCount++;
                i++;
            } else {
                currentMeetingCount--;
                j++;
            }
            maxMeetings = Math.max(maxMeetings, currentMeetingCount);
        }
        return maxMeetings;
    }
}
