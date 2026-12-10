class Solution {
    int total = 0;
    Boolean[][] dp;

    public boolean canPartition(int[] nums) {
        for (int t : nums) {
            total += t;
        }
        dp = new Boolean[nums.length][total + 1];
        return dfs(nums, 0, 0);
    }

    boolean dfs(int[] nums, int idx, int sum) {
        if (idx >= nums.length) {
            if (2 * sum == total) {
                return true;
            }
            return false;
        }
        if (dp[idx][sum] != null) {
            return dp[idx][sum];
        }
        boolean take = dfs(nums, idx + 1, sum + nums[idx]);
        boolean nottake = dfs(nums, idx + 1, sum);
        return dp[idx][sum] = take || nottake;
    }
}