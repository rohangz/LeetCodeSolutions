package problems.dp2;

import java.util.Arrays;

public class Problem97InterleavingStrings {

    private boolean isValid(int i, int j, int[][] dp) {
        return i < dp.length && j < dp[i].length;
    }

    private boolean isInterleaveRecursive(String s1, int i, String s2, int j, String s3, int[][] dp) {
        int k = (i + j);
        if (k == s3.length()) {
            return true;
        }
        boolean result = false;
        if (isValid(i, j, dp) && dp[i][j] != -1) {
            return dp[i][j] == 1;
        }
        if (i < s1.length() && s1.charAt(i) == s3.charAt(k)) {
            result = isInterleaveRecursive(s1, i + 1, s2, j, s3, dp);
        }
        if (j < s2.length() && s2.charAt(j) == s3.charAt(k)) {
            result = result || isInterleaveRecursive(s1, i, s2, j + 1, s3, dp);
        }
        if (isValid(i, j, dp)) {
            dp[i][j] = (result ? 1 : 0);
        }
        return result;
    }

    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }
        int[][] dp = new int[s1.length()][s2.length()];
        for (int[] d : dp) {
            Arrays.fill(d, -1);
        }
        return isInterleaveRecursive(s1, 0, s2, 0, s3, dp);
    }
}
