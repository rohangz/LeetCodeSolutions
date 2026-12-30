import java.util.*;

public class Problem417PacificAtlanticWaterFlow {
     private int [][]directions = new int[][]{{-1,0}, {0,-1}, {0,1}, {1,0}};

    private boolean canVisit(int [][]height, boolean [][]ocean, int r, int c) {
        return r>=0 && r<height.length && c>=0 && c<height[r].length && !ocean[r][c];
    }

    private void bfs(int [][]heights,boolean [][]ocean,Queue<int []> queue) {
        while(!queue.isEmpty()) {
            int []point=queue.poll();
            for(int []d: directions) {
                int r=point[0]+d[0];
                int c=point[1]+d[1];
                if (canVisit(heights, ocean, r, c) && heights[point[0]][point[1]]<=heights[r][c]) {
                    ocean[r][c]=true;
                    queue.add(new int[] {r, c});
                }
            }
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        Queue<int[]> pacQueue = new LinkedList<>();
        Queue<int[]> atlQueue = new LinkedList<>();
        boolean [][]canPac = new boolean[heights.length][heights[0].length];
        boolean [][]canAtl = new boolean[heights.length][heights[0].length];
        for(int i=0;i<heights[0].length;i++) {
            canPac[0][i]=true;
            pacQueue.add(new int []{0,i});
        }
        for(int i=0;i<heights.length;i++) {
            canPac[i][0]=true;
            pacQueue.add(new int []{i,0});
        }
        for(int i=0;i<heights[0].length;i++) {
            canAtl[heights.length-1][i]=true;
            atlQueue.add(new int[]{heights.length-1, i});
        }
        for(int i=0;i<heights.length;i++) {
            canAtl[i][heights[i].length-1]=true;
            atlQueue.add(new int[]{i,heights[i].length-1});
        }
        bfs(heights, canPac, pacQueue);
        bfs(heights, canAtl, atlQueue);
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<heights.length;i++) {
            for(int j=0;j<heights[i].length;j++)  {
                if (canPac[i][j]&&canAtl[i][j]) {
                    List<Integer> points = new ArrayList<>();
                    points.add(i);
                    points.add(j);
                    result.add(points);
                }
            }
        }
        return result;
    }
}
