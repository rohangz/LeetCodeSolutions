package problems.dp2;

import java.util.Arrays;
import java.util.HashMap;

public class Problem72EditDistance {

    int[][] directions = new int[][]{{1, 0}, {1, 1}, {0, 0}};

    private int minDistanceRecursive(String word1, int i1, String word2, int i2, int[][] cache) {
        if (i1 == word1.length()) {
            return word2.length() - i2;
        }
        if (i2 == word2.length()) {
            return word1.length() - i1;
        }
        if (cache[i1][i2] != -1) {
            return cache[i1][i2];
        }
        if (word1.charAt(i1) == word2.charAt(i2)) {
            return minDistanceRecursive(word1, i1 + 1, word2, i2 + 1, cache);
        }
        int result = Math.min(
                minDistanceRecursive(word1, i1 + 1, word2, i2, cache),
                minDistanceRecursive(word1, i1, word2, i2 + 1, cache)
        );
        result = Math.min(result, minDistanceRecursive(word1, i1 + 1, word2, i2 + 1, cache));
        cache[i1][i2] = 1 + result;
        return cache[i1][i2];
    }

    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()][word2.length()];
        for (int[] d : dp) {
            Arrays.fill(d, -1);
        }
        return minDistanceRecursive(word1, 0, word2, 0, dp);
    }
}
