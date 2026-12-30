package problems.uber;

import javax.swing.text.MaskFormatter;
import java.util.*;

public class Solution {

    private boolean dfs(Folder folder, Map<Integer, Folder> graph, String targetName, List<String> result) {
        result.add(folder.name);
        if (folder.name.equals(targetName)) {
            return true;
        }
        if (folder.ids != null) {
            for (Integer childId : folder.ids) {
                Folder child = graph.get(childId);
                if (child != null && dfs(child, graph, targetName, result)) {
                    return true;
                }
            }
        }
        result.remove(result.size() - 1);
        return false;
    }

    /*
     * Given a list of folders, print the path of a given folder from root.
     * If there is no path to the root folder, return an empty string.
     * Root level folders have id 0 (there can be more than one).
     *
     * Ex: [(0,[7,3],"abc"), (0,[],"xyz"), (3,[],"pqr"), (8,[],"def"), (7,[9],"ijk"), (9,[],"lmn")]
     *     printPath("lmn") = "abc" -> "ijk" -> "lmn"
     */
    public List<String> getPath(Folder[] folders, String targetName) {
        Map<Integer, Folder> graph = new HashMap<>();
        for (Folder folder : folders) {
            if (folder.id != 0) {
                graph.put(folder.id, folder);
            }
        }

        for (Folder folder : folders) {
            List<String> result = new ArrayList<>();
            if (folder.id == 0 && dfs(folder, graph, targetName, result)) { // root
                return result;
            }
        }
        return Collections.emptyList();
    }

    private String toString(int[] point) {
        return point[0] + "," + point[1];
    }

    private boolean isValid(int m, int n, int i, int j) {
        return i >= 0 && i < m && j >= 0 && j < n;
    }

    private static class MazeNode {
        final boolean[] connection;

        MazeNode() {
            this.connection = new boolean[4];
        }
    }

    public void mazeGenerationRandomWalker(int m, int n) {
        int total = m * n;
        MazeNode[][] maze = new MazeNode[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                maze[i][j] = new MazeNode();
            }
        }
        if (total > 1) {
        /*
            0 -> Up,
            1 -> Left,
            2 -> Down,
            3 -> right
         */
            Set<String> visited = new HashSet<>();
            int[][] dirs = new int[][]{{-1, 0}, {0, -1}, {1, 0}, {0, 1}};
            int[] opposite = new int[]{2, 3, 0, 1};
            Random rowGenerator = new Random();
            Random columnGenerator = new Random();
            int[] current = new int[]{rowGenerator.nextInt(0, m), columnGenerator.nextInt(0, n)};
            while (visited.size() < total) {
                visited.add(toString(current));
                int direction = new Random().nextInt(0, 4);
                while (!isValid(m, n, dirs[direction][0] + current[0], dirs[direction][1] + current[1])) {
                    direction = new Random().nextInt(0, 4);
                }
                int[] next = new int[]{dirs[direction][0] + current[0], dirs[direction][1] + current[1]};
                if (!visited.contains(toString(next))) {
                    maze[current[0]][current[1]].connection[direction] = true;
                    maze[next[0]][next[1]].connection[opposite[direction]] = true;
                }
                current = next;
            }
        }
        printMaze(maze);
    }

    private boolean isValid(int r, int c, MazeNode[][] maze) {
        return r >= 0 && r < maze.length && c >= 0 && c < maze[r].length;
    }

    private void dfs(MazeNode[][] maze, int r, int c, Set<String> visited, int[][] directions, Random generator) {
        if (!isValid(r, c, maze) || visited.contains(toString(new int[]{r, c}))) {
            return;
        }
        visited.add(toString(new int[]{r, c}));
        Set<Integer> directionsPicked = new HashSet<>();
        while (directionsPicked.size() < directions.length) {
            int i = generator.nextInt(0, 4);
            while (directionsPicked.contains(i)) {
                i = generator.nextInt(0, 4);
            }
            directionsPicked.add(i);
            int[] newPoint = new int[]{directions[i][0] + r, directions[i][1] + c};
            if (isValid(newPoint[0], newPoint[1], maze) && !visited.contains(toString(newPoint))) {
                maze[r][c].connection[i] = true;
                maze[newPoint[0]][newPoint[1]].connection[directions[i][2]] = true;
                dfs(maze, newPoint[0], newPoint[1], visited, directions, generator);
            }
        }
    }

    public void mazeGenerationDfs(int m, int n) {
        MazeNode[][] maze = new MazeNode[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                maze[i][j] = new MazeNode();
            }
        }
        int[][] directions = new int[][]{{-1, 0, 2}, {0, -1, 3}, {1, 0, 0}, {0, 1, 1}};
        Random generator = new Random();
        dfs(maze, generator.nextInt(0, m), generator.nextInt(0, n), new HashSet<>(), directions, generator);
        printMaze(maze);
    }

    private void printMaze(MazeNode[][] maze) {
        int m = maze.length, n = maze[0].length;
        StringBuilder sb = new StringBuilder();

        // top border
        sb.append("+").append("---+".repeat(n)).append("\n");

        for (int i = 0; i < m; i++) {
            StringBuilder cells = new StringBuilder("|");   // left border
            StringBuilder below = new StringBuilder("+");

            for (int j = 0; j < n; j++) {
                boolean[] open = maze[i][j].connection;
                cells.append("   ").append(open[3] ? " " : "|");    // 3 -> right
                below.append(open[2] ? "   " : "---").append("+");  // 2 -> down
            }
            sb.append(cells).append("\n").append(below).append("\n");
        }
        System.out.print(sb);
    }
}