package problems;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class Problem981TimeBasedKeyValueStore {
    public static class TimeMap {

        private final HashMap<String, List<Node>> timeMap;

        public TimeMap() {
            timeMap = new HashMap<>();
        }

        public void set(String key, String value, int timestamp) {
            List<Node> nodeList = timeMap.computeIfAbsent(key, k -> new ArrayList<>());
            nodeList.add(new Node(timestamp, value));
        }

        public String get(String key, int timestamp) {
            return this.fetchValueUsingBinarySearch(key, timestamp);
        }

        private String fetchValueUsingBinarySearch(String key, int timeStamp) {
            List<Node> nodeList = timeMap.get(key);
            if (nodeList == null || nodeList.isEmpty()) {
                return "";
            }
            int start = 0, end = nodeList.size() - 1;
            String finalResult = "";
            while (start <= end) {
                int mid = start + ((end - start) / 2);
                if (nodeList.get(mid).timeStamp == timeStamp) {
                    return nodeList.get(mid).value;
                }

                if (nodeList.get(mid).timeStamp < timeStamp) {
                    finalResult = nodeList.get(mid).value;
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
            return finalResult;
        }

        private static class Node {
            int timeStamp;
            String value;

            public Node(int timeStamp, String value) {
                this.timeStamp = timeStamp;
                this.value = value;
            }
        }
    }
}
