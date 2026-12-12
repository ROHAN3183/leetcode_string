class Solution {
  Integer[] dp1;
  Integer[] dp2;

  public int rob(int[] nums) {
    dp1 = new Integer[nums.length + 1];
    dp2 = new Integer[nums.length + 1];
    int n = nums.length;
    if (n <= 1) {
      return nums[0];
    }
    return Math.max(dfs(nums, 0, n - 2, dp1), dfs(nums, 1, n - 1, dp2));
  }

  int dfs(int[] arr, int idx, int end, Integer[] dp) {
    if (idx > end) {
      return 0;
    }
    if (dp[idx] != null) {
      return dp[idx];
    }
    int take = arr[idx] + dfs(arr, idx + 2, end, dp);
    int nottake = dfs(arr, idx + 1, end, dp);

    return dp[idx] = Math.max(take, nottake);
  }
}