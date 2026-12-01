class Solution {
    Integer[] dp;

    public int climbStairs(int n) {
        dp = new Integer[n + 1];
        return dfs(n);
    }

    int dfs(int n) {
        if (n < 0) {
            return 0;
        }
        if (n == 0) {
            return 1;
        }
        if (dp[n] != null) {
            return dp[n];
        }
        return dp[n] = dfs(n - 1) + dfs(n - 2);
    }
}