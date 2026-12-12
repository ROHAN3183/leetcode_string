class Solution {

    Integer[][] dp;

    public int minFallingPathSum(int[][] matrix) {

        int n = matrix.length;
        dp = new Integer[n][n];

        int result = Integer.MAX_VALUE;

        for (int col = 0; col < n; col++) {
            result = Math.min(result, dfs(matrix, 0, col));
        }

        return result;
    }

    int dfs(int[][] grid, int row, int col) {

        if (col < 0 || col >= grid.length) {
            return Integer.MAX_VALUE;
        }

        if (row == grid.length - 1) {
            return grid[row][col];
        }

        if (dp[row][col] != null) {
            return dp[row][col];
        }

        int left = dfs(grid, row + 1, col - 1);
        int down = dfs(grid, row + 1, col);
        int right = dfs(grid, row + 1, col + 1);

        int min = Math.min(left, Math.min(down, right));

        return dp[row][col] = grid[row][col] + min;
    }
}