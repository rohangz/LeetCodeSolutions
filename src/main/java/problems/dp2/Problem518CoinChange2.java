package problems.dp2;

import java.util.Arrays;

public class Problem518CoinChange2 {

    /**
    4 -> 22, 1111, 1122
        0   1   2   3   4
    1   1   1   1   1   1 
    2   1   1   2   2   3
    3   1   1   2   3   4
    **/
    private int dfs(int []coins, int i, int amount, int [][]dp) {
        if (i>=coins.length || amount<0) {
             return 0;
        }
        if (amount==0) {
            return 1;
        }
        if (dp[i][amount]!=-1) {
            return dp[i][amount];
        }
        dp[i][amount]= dfs(coins, i, amount-coins[i], dp) + dfs(coins, i+1, amount, dp);
        return dp[i][amount];
    }
    private int getCost(int [][]dp, int i, int j) {
        if (i<0 || j<0 || i>=dp.length || j>=dp[i].length) {
            return 0;
        }
        return dp[i][j];
    }
    public int change(int amount, int[] coins) {
        int [][]dp = new int[coins.length][amount+1];
        for(int []d : dp) {
            Arrays.fill(d, -1);
        }
        return dfs(coins, 0, amount, dp);
    }
}
