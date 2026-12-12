class Solution {
  Integer[][] dp;

  public int minimumTotal(List<List<Integer>> triangle) {
    dp = new Integer[triangle.size() + 1][triangle.size() + 1];
    return dfs(triangle, 0, 0);
  }

  int dfs(List<List<Integer>> list, int row, int col) {
    if (row == list.size()) {
      return 0;
    }
    if (dp[row][col] != null) {
      return dp[row][col];
    }
    int option1 = list.get(row).get(col) + dfs(list, row + 1, col);
    int option2 = list.get(row).get(col) + dfs(list, row + 1, col + 1);

    return dp[row][col] = Math.min(option1, option2);
  }
}