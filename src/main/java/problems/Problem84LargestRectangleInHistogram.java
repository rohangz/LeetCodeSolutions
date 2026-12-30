package problems;

import java.util.Stack;

public class Problem84LargestRectangleInHistogram {
    public int largestRectangleArea(int[] heights) {
        int maxArea=0;
        Stack<int []> stack = new Stack<>();
        for(int i=0;i<heights.length;i++) {
            int index=i;
            while(!stack.isEmpty() && stack.peek()[1]>heights[i]) {
                int []top=stack.pop();
                index=top[0];
                maxArea=Math.max(maxArea, (i-top[0])*top[1]);
            }
            stack.push(new int[] {index, heights[i]});
        }
        while(!stack.isEmpty()) {
            int []top=stack.pop();
            maxArea=Math.max(maxArea, (heights.length-top[0])*top[1]);
        }
        return maxArea;
    }
}
