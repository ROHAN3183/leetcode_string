class Solution {

    Integer[][][] dp;

    public int cherryPickup(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        dp = new Integer[n][m][m];

        return dfs(grid, 0, 0, m - 1);
    }

    int dfs(int[][] grid, int row, int y1, int y2) {

        if (y1 < 0 || y2 < 0 || y1 >= grid[0].length || y2 >= grid[0].length) {
            return Integer.MIN_VALUE;
        }

        if (row == grid.length) {
            return 0;
        }

        if (dp[row][y1][y2] != null) {
            return dp[row][y1][y2];
        }

        int cherries = grid[row][y1];

        if (y1 != y2) {
            cherries += grid[row][y2];
        }

        int max = Integer.MIN_VALUE;

        for (int i = -1; i <= 1; i++) {

            for (int j = -1; j <= 1; j++) {

                int ans = dfs(grid, row + 1, y1 + i, y2 + j);

                max = Math.max(max, ans);
            }
        }

        return dp[row][y1][y2] = cherries + max;
    }
}