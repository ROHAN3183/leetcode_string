class Solution {
  Integer[][] dp;

  public int minFallingPathSum(int[][] matrix) {
    dp = new Integer[matrix.length + 1][matrix.length + 1];
    int result = Integer.MAX_VALUE;
    for (int i = 0; i < matrix[0].length; i++) {
      result = Math.min(result, dfs(matrix, 0, i));
    }
    return result;
  }

  int dfs(int[][] grid, int row, int col) {
    if (row == grid.length) {
      return 0;
    }
    if (col >= grid[0].length || col < 0) {
      return Integer.MAX_VALUE;
    }

    if (dp[row][col] != null) {
      return dp[row][col];
    }
    int takeRightDiagonal = Integer.MAX_VALUE;
    int takeLeftDiagoanl = Integer.MAX_VALUE;
    int takeBottom = Integer.MAX_VALUE;

    int ans1 = dfs(grid, row + 1, col - 1);
    int ans2 = dfs(grid, row + 1, col + 1);
    int ans3 = dfs(grid, row + 1, col);
    if (ans1 != Integer.MAX_VALUE) {
      takeRightDiagonal = Math.min(ans1 + grid[row][col], takeRightDiagonal);
    }
    if (ans2 != Integer.MAX_VALUE) {
      takeLeftDiagoanl = Math.min(ans2 + grid[row][col], takeLeftDiagoanl);
    }
    if (ans3 != Integer.MAX_VALUE) {
      takeBottom = Math.min(ans3 + grid[row][col], takeBottom);
    }

    return dp[row][col] = Math.min(takeRightDiagonal, Math.min(takeLeftDiagoanl, takeBottom));
  }
}