package problems;

import java.util.*;

public class Problem130SurroundedRegions {
    private Queue<int[]> createQueue(char [][]board) {
        Queue<int[]> result = new LinkedList<>();
        for(int i=0;i<board.length;i++) {
            for(int j=0;j<board[i].length;j++) {
                if (board[i][j]=='O' && (i==0 || j==0 || i==(board.length-1) || (j==board[i].length-1))) {
                    result.add(new int [] {i, j});
                }
            }
        }
        return result;
    }

    private boolean canVisit(char [][]board, int i, int j) {
        return i>=0 && i<board.length && j>=0 && j<board[i].length && board[i][j]=='O';
    }
    private void bfs(char [][]board, Queue<int[]> queue) {
        int [][]directions=new int [][]{{-1,0}, {0,-1}, {0,1},{1,0}};
        while(!queue.isEmpty()) {
            int size=queue.size();
            while(size>0) {
                int []point=queue.poll();
                board[point[0]][point[1]]='T';
                for(int []d: directions) {
                    int r=point[0]+d[0];
                    int c=point[1]+d[1];
                    if (canVisit(board, r, c)) {
                        queue.add(new int[] {r, c});
                    }
                }
                size--;
            }
        }
    }

    private void removeRegions(char [][]board) {
        for(int i=0;i<board.length;i++) {
            for(int j=0;j<board[i].length;j++) {
                if(board[i][j]=='T') {
                    board[i][j]='O';
                } else {
                    board[i][j]='X';
                }
            }
        }
    }
    public void solve(char[][] board) {
        Queue<int[]> queue=createQueue(board);
        bfs(board, queue);
        removeRegions(board);
    }
}
