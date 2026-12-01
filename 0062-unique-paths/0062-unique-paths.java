class Solution {
    Integer[][] dp;

    public int uniquePaths(int m, int n) {
        dp = new Integer[m + 1][n + 1];
        return dfs(m, n, 0, 0);
    }

    int dfs(int m, int n, int i, int j) {

        if (i >= m || j >= n) {
            return 0;
        }
        if (i == m - 1 && j == n - 1) {
            return 1;
        }
        if (dp[i][j] != null) {
            return dp[i][j];
        }
        int right = dfs(m, n, i, j + 1);
        int down = dfs(m, n, i + 1, j);

        return dp[i][j] = right + down;
    }
}