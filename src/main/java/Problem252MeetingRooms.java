import java.util.*;

public class Problem252MeetingRooms {

    public static class Interval {
        public int start, end;

        public Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    private boolean isOverlapping(Interval a, Interval b) {
        if (a.start>b.start) {
            Interval temp=a;
            a=b;
            b=temp;
        }
        return b.start<a.end;
    }

    private int search(List<Interval> intervals, int l, int h, int s) {
        int index=-1;
        while(l<=h) {
            int m=(l+(h-l)/2);
            if (isOverlapping(intervals.get(m), intervals.get(s))) {
                index=m;
                l=m+1;
            } else {
                h=m-1;
            }
        }
        return index;
    }
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, new Comparator<>(){
            public int compare(Interval a, Interval b) {
                if (a.start==b.start) {
                    return a.end-b.end;
                }
                return a.start-b.start;
            }
        });
        int count=0;
        for(int i=0;i<intervals.size();i++) {
            int found=search(intervals, i+1, intervals.size()-1, i);
            if (found!=-1) {
                count=count+(found-i);
            }
        }
        return count==0;
    }
}
