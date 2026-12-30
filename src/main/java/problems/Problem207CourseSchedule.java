package problems;

import java.util.*;

public class Problem207CourseSchedule {
   
    /**
        [[1,4],[2,4],[3,1],[3,2]]
        4-> 1 -> 3
            2 -> 
    [0]-> []
    [1]-> [3]
    [2]-> [3]
    [3]->[]
    [4]->[1,2]
    **/
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjList = new ArrayList<>(numCourses);
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<numCourses;i++) {
            adjList.add(new ArrayList<>());
        }
        int []inDegree = new int[numCourses];
        for(int []p: prerequisites) {
            int from=p[1];
            int to=p[0];
            adjList.get(from).add(to);
            inDegree[to]++;
        }
        for(int i=0;i<inDegree.length;i++) {
            if(inDegree[i]==0) {
                queue.add(i);
            }
        }
        Set<Integer> visited = new HashSet<>();
        while(!queue.isEmpty()) {
            int current=queue.poll();
            visited.add(current);
            for(int neighbor: adjList.get(current)) {
                inDegree[neighbor]--;
                if(inDegree[neighbor]==0) {
                    queue.add(neighbor);
                }
            }
        }
        for(int i: inDegree) {
            if (i!=0){ 
                return false;
            }
        }
        return true;
    }
}
