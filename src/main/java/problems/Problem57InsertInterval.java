package problems;

import java.util.Stack;

public class Problem57InsertInterval {

    private boolean isOverlapping(int []i1, int []i2) {
        if (i1[0]>i2[0]) {
            int []temp=i1;
            i1=i2;
            i2=temp;
        }
        return i2[0]<=i1[1];
    }

    private int []combine(int []i1, int []i2) {
        return new int[] {Math.min(i1[0],i2[0]), Math.max(i1[1], i2[1])};
    }
    public int[][] insert(int[][] intervals, int[] newInterval) {
        Stack<int []> stack = new Stack<>();
        int [][]l1=intervals;
        int [][]l2=new int[][] { {newInterval[0], newInterval[1] }};
        int i=0,j=0;
        while(i<l1.length && j<l2.length) {
            int []i1=l1[i];
            int []i2=l2[j];
            int []toInsert=new int[2];
            if (i1[0]<i2[0]) {
                toInsert=i1;
                i++;
            } else {
                toInsert=i2;
                j++;
            }
            if (stack.isEmpty()) {
                stack.push(toInsert);
            } else {
                int []top=stack.peek();
                if (isOverlapping(top, toInsert)) {
                    stack.pop();
                    stack.push(combine(top, toInsert));
                } else {
                    stack.push(toInsert);
                }
            }
        }
        while(i<l1.length) {
            int []toInsert=l1[i];
            if (stack.isEmpty()) {
                stack.push(toInsert);
            } else {
                int []top=stack.peek();
                if (isOverlapping(top, toInsert)) {
                    stack.pop();
                    stack.push(combine(top, toInsert));
                } else {
                    stack.push(toInsert);
                }
            }
            i++;
        }
        while(j<l2.length) {
            int []toInsert=l2[j];
            if (stack.isEmpty()) {
                stack.push(toInsert);
            } else {
                int []top=stack.peek();
                if (isOverlapping(top, toInsert)) {
                    stack.pop();
                    stack.push(combine(top, toInsert));
                } else {
                    stack.push(toInsert);
                }
            }
            j++;
        }
        int [][]result = new int[stack.size()][2];
        for(i=result.length-1;i>=0;i--) {
            int []top=stack.pop();
            result[i][0]=top[0];
            result[i][1]=top[1];
        }
        return result;
    }
}
